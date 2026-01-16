<template>
  <div class="merchant-dashboard">
    <el-container>
      <el-header>
        <h2>商家管理后台</h2>
        <el-button @click="logout">退出</el-button>
      </el-header>
      <el-container>
        <el-aside width="200px">
          <el-menu :default-active="activeMenu" @select="handleMenuSelect">
            <el-menu-item index="dishes">菜品管理</el-menu-item>
            <el-menu-item index="orders">订单管理</el-menu-item>
            <el-menu-item index="info">店铺信息</el-menu-item>
          </el-menu>
        </el-aside>
        <el-main>
          <div v-if="activeMenu === 'dishes'">
            <h3>菜品管理</h3>
            <el-button type="primary" @click="showAddDishDialog">添加菜品</el-button>
            <el-table :data="dishes" style="margin-top: 20px">
              <el-table-column prop="name" label="菜品名称"></el-table-column>
              <el-table-column prop="price" label="价格"></el-table-column>
              <el-table-column prop="stock" label="库存"></el-table-column>
              <el-table-column prop="status" label="状态">
                <template slot-scope="scope">
                  {{ scope.row.status === 1 ? '上架' : '下架' }}
                </template>
              </el-table-column>
              <el-table-column label="操作">
                <template slot-scope="scope">
                  <el-button size="small" @click="editDish(scope.row)">编辑</el-button>
                  <el-button size="small" type="danger" @click="deleteDish(scope.row.id)">删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
          <div v-if="activeMenu === 'orders'">
            <h3>订单管理</h3>
            <el-table :data="orders">
              <el-table-column prop="orderNo" label="订单号"></el-table-column>
              <el-table-column prop="actualAmount" label="金额"></el-table-column>
              <el-table-column label="状态">
                <template slot-scope="scope">
                  {{ getStatusText(scope.row.orderStatus) }}
                </template>
              </el-table-column>
              <el-table-column label="操作">
                <template slot-scope="scope">
                  <el-button v-if="scope.row.orderStatus === 1" type="primary" size="small" @click="acceptOrder(scope.row.id)">接单</el-button>
                  <el-button v-if="scope.row.orderStatus === 1" size="small" @click="rejectOrder(scope.row.id)">拒单</el-button>
                  <el-button v-if="scope.row.orderStatus === 2" type="success" size="small" @click="completeOrder(scope.row.id)">完成</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
          <div v-if="activeMenu === 'info'">
            <h3>店铺信息</h3>
            <el-form :model="merchantInfo" label-width="120px">
              <el-form-item label="店铺名称">
                <el-input v-model="merchantInfo.name"></el-input>
              </el-form-item>
              <el-form-item label="配送费">
                <el-input-number v-model="merchantInfo.deliveryFee" :precision="2"></el-input-number>
              </el-form-item>
              <el-form-item label="起送价">
                <el-input-number v-model="merchantInfo.minOrderPrice" :precision="2"></el-input-number>
              </el-form-item>
              <el-form-item label="营业状态">
                <el-switch v-model="merchantInfo.status" :active-value="1" :inactive-value="0"></el-switch>
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="updateMerchantInfo">保存</el-button>
              </el-form-item>
            </el-form>
          </div>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script>
export default {
  name: 'MerchantDashboard',
  data() {
    return {
      activeMenu: 'dishes',
      dishes: [],
      orders: [],
      merchantInfo: {}
    }
  },
  mounted() {
    this.loadDishes()
    this.loadOrders()
    this.loadMerchantInfo()
  },
  methods: {
    handleMenuSelect(key) {
      this.activeMenu = key
    },
    async loadDishes() {
      try {
        // 从token中获取merchantId，或者从merchantInfo中获取
        const merchantId = this.merchantInfo.id || this.$store.state.user?.id
        if (!merchantId) {
          await this.loadMerchantInfo()
        }
        const res = await this.$http.get('/dish/list', {
          params: { merchantId: this.merchantInfo.id || merchantId }
        })
        this.dishes = res.data || []
      } catch (error) {
        console.error(error)
      }
    },
    async loadOrders() {
      try {
        const res = await this.$http.get('/merchant/orders')
        this.orders = res.data || []
      } catch (error) {
        console.error(error)
      }
    },
    async loadMerchantInfo() {
      try {
        const res = await this.$http.get('/merchant/info')
        this.merchantInfo = res.data || {}
        // 确保status是数字类型
        if (this.merchantInfo.status !== undefined) {
          this.merchantInfo.status = Number(this.merchantInfo.status)
        }
      } catch (error) {
        console.error(error)
      }
    },
    showAddDishDialog() {
      this.$message.info('添加菜品功能开发中')
    },
    editDish(dish) {
      this.$message.info('编辑菜品功能开发中')
    },
    async deleteDish(id) {
      try {
        await this.$http.delete(`/dish/${id}`)
        this.$message.success('删除成功')
        this.loadDishes()
      } catch (error) {
        console.error(error)
      }
    },
    async acceptOrder(id) {
      try {
        await this.$http.post(`/order/accept/${id}`)
        this.$message.success('接单成功')
        this.loadOrders()
      } catch (error) {
        console.error(error)
      }
    },
    async rejectOrder(id) {
      try {
        await this.$http.post(`/order/reject/${id}`)
        this.$message.success('拒单成功')
        this.loadOrders()
      } catch (error) {
        console.error(error)
      }
    },
    async completeOrder(id) {
      try {
        await this.$http.post(`/order/complete/${id}`)
        this.$message.success('订单完成')
        this.loadOrders()
      } catch (error) {
        console.error(error)
      }
    },
    async updateMerchantInfo() {
      try {
        await this.$http.put('/merchant/info', this.merchantInfo)
        this.$message.success('更新成功')
      } catch (error) {
        console.error(error)
      }
    },
    getStatusText(status) {
      const statusMap = {
        0: '待支付',
        1: '待接单',
        2: '已接单',
        3: '配送中',
        4: '已完成',
        '-1': '已取消'
      }
      return statusMap[status] || '未知'
    },
    logout() {
      this.$store.dispatch('logout')
      this.$router.push('/merchant/login')
    }
  }
}
</script>

<style scoped>
.merchant-dashboard {
  min-height: 100vh;
}
</style>
