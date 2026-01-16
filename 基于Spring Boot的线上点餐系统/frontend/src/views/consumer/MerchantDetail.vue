<template>
  <div class="merchant-detail">
    <el-header>
      <el-button @click="$router.back()">返回</el-button>
      <h2>{{ merchant.name }}</h2>
    </el-header>
    <el-main>
      <el-tabs v-model="activeTab">
        <el-tab-pane label="推荐" name="recommended">
          <div class="dish-list">
            <el-card v-for="dish in recommendedDishes" :key="dish.id" class="dish-card">
              <img :src="dish.image || '/default-dish.png'" class="dish-image" />
              <h4>{{ dish.name }}</h4>
              <p class="price">¥{{ dish.discountPrice || dish.price }}</p>
              <el-button type="primary" size="small" @click="addToCart(dish)">加入购物车</el-button>
            </el-card>
          </div>
        </el-tab-pane>
        <el-tab-pane v-for="category in categories" :key="category.id" :label="category.name" :name="category.id.toString()">
          <div class="dish-list">
            <el-card v-for="dish in getDishesByCategory(category.id)" :key="dish.id" class="dish-card">
              <img :src="dish.image || '/default-dish.png'" class="dish-image" />
              <h4>{{ dish.name }}</h4>
              <p class="price">¥{{ dish.discountPrice || dish.price }}</p>
              <el-button type="primary" size="small" @click="addToCart(dish)">加入购物车</el-button>
            </el-card>
          </div>
        </el-tab-pane>
      </el-tabs>
    </el-main>
    <el-footer>
      <div class="cart-summary">
        <span>购物车: {{ cartItemCount }} 件</span>
        <el-button type="primary" @click="$router.push('/cart')">去结算</el-button>
      </div>
    </el-footer>
  </div>
</template>

<script>
export default {
  name: 'MerchantDetail',
  data() {
    return {
      merchantId: null,
      merchant: {},
      categories: [],
      recommendedDishes: [],
      allDishes: [],
      activeTab: 'recommended',
      cartItemCount: 0
    }
  },
  mounted() {
    this.merchantId = this.$route.params.id
    this.loadMerchantInfo()
    this.loadCategories()
    this.loadRecommendedDishes()
    this.loadAllDishes()
  },
  methods: {
    async loadMerchantInfo() {
      try {
        const res = await this.$http.get('/merchant/info', {
          headers: { Authorization: 'Bearer ' + this.$store.state.token }
        })
        this.merchant = res.data
      } catch (error) {
        // 如果未登录，可以获取商家列表
        const res = await this.$http.get('/merchant/list', {
          params: { status: 1 }
        })
        this.merchant = res.data.find(m => m.id == this.merchantId) || {}
      }
    },
    async loadCategories() {
      // 加载分类
    },
    async loadRecommendedDishes() {
      try {
        const res = await this.$http.get('/dish/recommended', {
          params: { merchantId: this.merchantId }
        })
        this.recommendedDishes = res.data || []
      } catch (error) {
        console.error(error)
      }
    },
    async loadAllDishes() {
      try {
        const res = await this.$http.get('/dish/list', {
          params: { merchantId: this.merchantId, status: 1 }
        })
        this.allDishes = res.data || []
      } catch (error) {
        console.error(error)
      }
    },
    getDishesByCategory(categoryId) {
      return this.allDishes.filter(dish => dish.categoryId === categoryId)
    },
    async addToCart(dish) {
      if (!this.$store.state.token) {
        this.$message.warning('请先登录')
        this.$router.push('/login')
        return
      }
      try {
        await this.$http.post('/cart/add', {
          dishId: dish.id,
          dishName: dish.name,
          dishImage: dish.image,
          price: dish.discountPrice || dish.price,
          quantity: 1,
          merchantId: this.merchantId
        })
        this.$message.success('已加入购物车')
        this.cartItemCount++
      } catch (error) {
        console.error(error)
      }
    }
  }
}
</script>

<style scoped>
.merchant-detail {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.dish-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 15px;
  padding: 20px;
}

.dish-card {
  text-align: center;
}

.dish-image {
  width: 100%;
  height: 150px;
  object-fit: cover;
  border-radius: 4px;
}

.price {
  color: #f56c6c;
  font-size: 18px;
  font-weight: bold;
  margin: 10px 0;
}

.cart-summary {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 20px;
  background: #fff;
  border-top: 1px solid #eee;
}
</style>
