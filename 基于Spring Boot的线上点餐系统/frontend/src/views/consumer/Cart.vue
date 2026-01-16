<template>
  <div class="cart">
    <el-header>
      <h2>购物车</h2>
    </el-header>
    <el-main>
      <el-table :data="cartItems" v-if="cartItems.length > 0">
        <el-table-column prop="dishName" label="菜品"></el-table-column>
        <el-table-column prop="price" label="单价"></el-table-column>
        <el-table-column label="数量">
          <template slot-scope="scope">
            <el-input-number v-model="scope.row.quantity" :min="1" @change="updateQuantity(scope.row)"></el-input-number>
          </template>
        </el-table-column>
        <el-table-column label="小计">
          <template slot-scope="scope">
            ¥{{ (scope.row.price * scope.row.quantity).toFixed(2) }}
          </template>
        </el-table-column>
        <el-table-column label="操作">
          <template slot-scope="scope">
            <el-button type="danger" size="small" @click="removeItem(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-empty v-else description="购物车为空"></el-empty>
      <div class="cart-total" v-if="cartItems.length > 0">
        <p>总计: ¥{{ totalAmount.toFixed(2) }}</p>
        <el-button type="primary" @click="checkout">去结算</el-button>
      </div>
    </el-main>
  </div>
</template>

<script>
export default {
  name: 'Cart',
  data() {
    return {
      cartItems: []
    }
  },
  computed: {
    totalAmount() {
      return this.cartItems.reduce((sum, item) => {
        return sum + item.price * item.quantity
      }, 0)
    }
  },
  mounted() {
    this.loadCart()
  },
  methods: {
    async loadCart() {
      try {
        const res = await this.$http.get('/cart/list')
        this.cartItems = res.data || []
      } catch (error) {
        console.error(error)
      }
    },
    async updateQuantity(item) {
      try {
        await this.$http.put('/cart/update', null, {
          params: { dishId: item.dishId, quantity: item.quantity }
        })
      } catch (error) {
        console.error(error)
      }
    },
    async removeItem(item) {
      try {
        await this.$http.delete('/cart/remove', {
          params: { dishId: item.dishId }
        })
        this.loadCart()
      } catch (error) {
        console.error(error)
      }
    },
    checkout() {
      this.$message.info('结算功能开发中')
    }
  }
}
</script>

<style scoped>
.cart-total {
  text-align: right;
  padding: 20px;
  font-size: 18px;
}
</style>
