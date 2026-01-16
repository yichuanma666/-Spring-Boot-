<template>
  <div class="home">
    <el-header>
      <div class="header-content">
        <h1>线上点餐系统</h1>
        <div class="header-right">
          <el-button v-if="!isLogin" @click="$router.push('/login')">登录</el-button>
          <el-button v-if="!isLogin" @click="$router.push('/register')">注册</el-button>
          <el-button v-if="isLogin" @click="$router.push('/cart')">
            <i class="el-icon-shopping-cart-full"></i> 购物车
          </el-button>
          <el-button v-if="isLogin" @click="$router.push('/orders')">我的订单</el-button>
          <el-button v-if="isLogin" @click="logout">退出</el-button>
        </div>
      </div>
    </el-header>
    <el-main>
      <div class="search-bar">
        <el-input
          v-model="searchKeyword"
          placeholder="搜索商家或菜品"
          @keyup.enter.native="search"
        >
          <el-button slot="append" icon="el-icon-search" @click="search"></el-button>
        </el-input>
      </div>
      <div class="merchant-list">
        <el-card v-for="merchant in merchants" :key="merchant.id" class="merchant-card">
          <div @click="goToMerchant(merchant.id)">
            <img :src="merchant.logo || '/default-logo.png'" class="merchant-logo" />
            <h3>{{ merchant.name }}</h3>
            <p>{{ merchant.description }}</p>
            <div class="merchant-info">
              <span>评分: {{ merchant.rating }}</span>
              <span>月售: {{ merchant.salesCount }}</span>
              <span>起送: ¥{{ merchant.minOrderPrice }}</span>
            </div>
          </div>
        </el-card>
      </div>
    </el-main>
  </div>
</template>

<script>
export default {
  name: 'Home',
  data() {
    return {
      searchKeyword: '',
      merchants: []
    }
  },
  computed: {
    isLogin() {
      return !!this.$store.state.token
    }
  },
  mounted() {
    this.loadMerchants()
  },
  methods: {
    async loadMerchants() {
      try {
        const res = await this.$http.get('/merchant/list', { params: { status: 1 } })
        this.merchants = res.data || []
      } catch (error) {
        console.error(error)
      }
    },
    search() {
      // 搜索功能
      this.$message.info('搜索功能开发中')
    },
    goToMerchant(id) {
      this.$router.push(`/merchant/${id}`)
    },
    logout() {
      this.$store.dispatch('logout')
      this.$router.push('/login')
    }
  }
}
</script>

<style scoped>
.home {
  min-height: 100vh;
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
}

.header-right {
  display: flex;
  gap: 10px;
}

.search-bar {
  max-width: 600px;
  margin: 20px auto;
}

.merchant-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
  padding: 20px;
}

.merchant-card {
  cursor: pointer;
  transition: transform 0.3s;
}

.merchant-card:hover {
  transform: translateY(-5px);
}

.merchant-logo {
  width: 100%;
  height: 200px;
  object-fit: cover;
  border-radius: 4px;
}

.merchant-info {
  display: flex;
  justify-content: space-between;
  margin-top: 10px;
  color: #666;
}
</style>
