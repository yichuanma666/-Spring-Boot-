<template>
  <div class="orders">
    <el-header>
      <h2>我的订单</h2>
    </el-header>
    <el-main>
      <el-table :data="orders">
        <el-table-column prop="orderNo" label="订单号"></el-table-column>
        <el-table-column prop="actualAmount" label="金额"></el-table-column>
        <el-table-column label="状态">
          <template slot-scope="scope">
            {{ getStatusText(scope.row.orderStatus) }}
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="下单时间"></el-table-column>
        <el-table-column label="操作">
          <template slot-scope="scope">
            <el-button size="small" @click="viewOrder(scope.row)">查看</el-button>
            <el-button v-if="scope.row.orderStatus === 0" type="primary" size="small" @click="payOrder(scope.row)">支付</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-main>
  </div>
</template>

<script>
export default {
  name: 'Orders',
  data() {
    return {
      orders: []
    }
  },
  mounted() {
    this.loadOrders()
  },
  methods: {
    async loadOrders() {
      try {
        const res = await this.$http.get('/order/list')
        this.orders = res.data || []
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
    viewOrder(order) {
      this.$message.info('查看订单详情')
    },
    async payOrder(order) {
      try {
        await this.$http.post(`/order/pay/${order.id}`)
        this.$message.success('支付成功')
        this.loadOrders()
      } catch (error) {
        console.error(error)
      }
    }
  }
}
</script>

<style scoped>
.orders {
  min-height: 100vh;
}
</style>
