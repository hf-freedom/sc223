<template>
  <div class="package-list">
    <el-card>
      <div slot="header" class="clearfix">
        <span>包裹列表</span>
        <el-button style="float: right; padding: 3px 0" type="primary" size="small" @click="refresh">刷新</el-button>
      </div>
      <el-table :data="tableData" border stripe>
        <el-table-column prop="packageNo" label="包裹编号" width="150"></el-table-column>
        <el-table-column prop="phone" label="手机号" width="120"></el-table-column>
        <el-table-column prop="pickCode" label="取件码" width="100">
          <template slot-scope="scope">
            <el-tag type="primary" v-if="scope.row.status === '待取件'">{{ scope.row.pickCode }}</el-tag>
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column prop="shelfLocation" label="货架位置" width="120">
          <template slot-scope="scope">
            <el-tag type="success" size="small" v-if="scope.row.status === '待取件'">{{ scope.row.shelfLocation }}</el-tag>
            <span v-else>{{ scope.row.shelfLocation }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="courier" label="快递公司" width="100"></el-table-column>
        <el-table-column prop="status" label="状态" width="120">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.status)">
              <i :class="getStatusIcon(scope.row.status)" class="el-icon--left"></i>
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="isOverdue" label="超期状态" width="100">
          <template slot-scope="scope">
            <el-tag type="danger" v-if="scope.row.isOverdue">{{ scope.row.overdueLevel }}</el-tag>
            <span v-else>正常</span>
          </template>
        </el-table-column>
        <el-table-column prop="inTime" label="入库时间" width="200"></el-table-column>
        <el-table-column prop="outTime" label="出库时间" width="200">
          <template slot-scope="scope">
            <span v-if="scope.row.outTime">{{ scope.row.outTime }}</span>
            <span v-else>-</span>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-card style="margin-top: 20px;">
      <div slot="header" class="clearfix">
        <span>批量出库</span>
      </div>
      <el-alert
        title="系统将自动校验每个包裹状态，只有【待取件】状态的包裹可以出库"
        type="warning"
        :closable="false"
        show-icon
        style="margin-bottom: 15px;"
      >
      </el-alert>
      <el-checkbox-group v-model="selectedPackages">
        <el-checkbox v-for="item in pendingPackages" :key="item.id" :label="item.id">
          <span style="display: inline-block; width: 120px;">{{ item.packageNo }}</span>
          <span style="display: inline-block; width: 130px;">{{ item.phone }}</span>
          <el-tag size="mini" type="success">{{ item.shelfLocation }}</el-tag>
        </el-checkbox>
      </el-checkbox-group>
      <div v-if="pendingPackages.length === 0" style="text-align: center; padding: 20px; color: #909399;">
        暂无待取件包裹
      </div>
      <div style="margin-top: 20px;">
        <span style="margin-right: 15px;">已选择 <strong style="color: #F56C6C;">{{ selectedPackages.length }}</strong> 个包裹</span>
        <el-button type="danger" @click="batchOut" :disabled="selectedPackages.length === 0">批量出库</el-button>
        <el-button @click="selectedPackages = []" size="small">清空选择</el-button>
      </div>
    </el-card>

    <el-dialog title="批量出库结果" :visible.sync="batchResultVisible" width="600px">
      <el-alert
        :title="'成功出库 ' + batchResult.length + ' 个包裹，货架位置已释放'"
        type="success"
        :closable="false"
        show-icon
        style="margin-bottom: 15px;"
      >
      </el-alert>
      <el-table :data="batchResult" border size="small">
        <el-table-column prop="packageNo" label="包裹编号" width="150"></el-table-column>
        <el-table-column prop="phone" label="手机号" width="130"></el-table-column>
        <el-table-column prop="shelfLocation" label="货架位置" width="100">
          <template slot-scope="scope">
            <span style="text-decoration: line-through; color: #909399;">{{ scope.row.shelfLocation }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag type="success" size="mini">已取出</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="outTime" label="出库时间"></el-table-column>
      </el-table>
      <div slot="footer" class="dialog-footer">
        <el-button @click="batchResultVisible = false; loadData()">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'PackageList',
  data() {
    return {
      tableData: [],
      selectedPackages: [],
      batchResultVisible: false,
      batchResult: []
    }
  },
  computed: {
    pendingPackages() {
      return this.tableData.filter(item => item.status === '待取件')
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    loadData() {
      this.$http.get('/api/package/list').then(res => {
        if (res.data.success) {
          this.tableData = res.data.data
        }
      })
    },
    refresh() {
      this.loadData()
      this.$message.success('刷新成功')
    },
    getStatusType(status) {
      if (status === '待取件') return 'warning'
      if (status === '已取出') return 'success'
      return 'info'
    },
    getStatusIcon(status) {
      if (status === '待取件') return 'el-icon-time'
      if (status === '已取出') return 'el-icon-check'
      return 'el-icon-info'
    },
    batchOut() {
      this.$confirm('确认批量出库选中的 ' + this.selectedPackages.length + ' 个包裹？\n系统将自动校验每个包裹状态，全部校验通过后才能出库', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$http.post('/api/package/batchOut', { packageIds: this.selectedPackages }).then(res => {
          if (res.data.success) {
            this.batchResult = res.data.data
            this.batchResultVisible = true
            this.selectedPackages = []
          } else {
            this.$message.error(res.data.message)
          }
        }).catch(err => {
          this.$message.error('批量出库失败，请检查网络')
        })
      }).catch(() => {})
    }
  }
}
</script>

<style scoped>
.package-list {
  padding: 20px;
}
</style>
