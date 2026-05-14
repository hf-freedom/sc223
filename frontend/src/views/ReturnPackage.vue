<template>
  <div class="return-package">
    <el-card>
      <div slot="header" class="clearfix">
        <span>退回件登记</span>
      </div>
      <el-form :model="form" label-width="120px" ref="form">
        <el-form-item label="选择包裹" prop="packageId">
          <el-select v-model="form.packageId" placeholder="请选择" filterable>
            <el-option v-for="item in overduePackages" :key="item.id" :label="item.packageNo + ' - ' + item.phone + ' (' + item.overdueLevel + ')'" :value="item.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="退回原因" prop="reason">
          <el-input v-model="form.reason"></el-input>
        </el-form-item>
        <el-form-item label="退回地址" prop="returnAddress">
          <el-input v-model="form.returnAddress"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitForm">登记</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card style="margin-top: 20px;">
      <div slot="header" class="clearfix">
        <span>退回件列表</span>
        <el-button style="float: right; padding: 3px 0" type="primary" size="small" @click="loadReturnList">刷新</el-button>
      </div>
      <el-table :data="returnList" border stripe>
        <el-table-column prop="packageNo" label="包裹编号" width="150"></el-table-column>
        <el-table-column prop="phone" label="手机号" width="120"></el-table-column>
        <el-table-column prop="reason" label="退回原因" width="120"></el-table-column>
        <el-table-column prop="returnAddress" label="退回地址" min-width="200"></el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === '待寄出' ? 'warning' : 'success'">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="登记时间" width="200"></el-table-column>
        <el-table-column label="操作" width="100">
          <template slot-scope="scope">
            <el-button type="primary" size="mini" @click="sendReturn(scope.row.id)" v-if="scope.row.status === '待寄出'">寄出</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'ReturnPackage',
  data() {
    return {
      form: {
        packageId: '',
        reason: '',
        returnAddress: ''
      },
      packages: [],
      returnList: []
    }
  },
  computed: {
    overduePackages() {
      return this.packages.filter(item => item.isOverdue && item.status === '待取件')
    }
  },
  mounted() {
    this.loadPackageList()
    this.loadReturnList()
  },
  methods: {
    loadPackageList() {
      this.$http.get('/api/package/list').then(res => {
        if (res.data.success) {
          this.packages = res.data.data
        }
      })
    },
    loadReturnList() {
      this.$http.get('/api/return/list').then(res => {
        if (res.data.success) {
          this.returnList = res.data.data
        }
      })
    },
    submitForm() {
      this.$http.post('/api/return/create', this.form).then(res => {
        if (res.data.success) {
          this.$message.success('登记成功')
          this.resetForm()
          this.loadReturnList()
          this.loadPackageList()
        } else {
          this.$message.error(res.data.message)
        }
      })
    },
    resetForm() {
      this.$refs.form.resetFields()
    },
    sendReturn(id) {
      this.$http.post('/api/return/send/' + id).then(res => {
        if (res.data.success) {
          this.$message.success('寄出成功')
          this.loadReturnList()
        } else {
          this.$message.error(res.data.message)
        }
      })
    }
  }
}
</script>

<style scoped>
.return-package {
  padding: 20px;
}
</style>
