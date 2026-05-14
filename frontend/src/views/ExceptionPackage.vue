<template>
  <div class="exception-package">
    <el-card>
      <div slot="header" class="clearfix">
        <span>异常件登记</span>
      </div>
      <el-form :model="form" label-width="120px" ref="form">
        <el-form-item label="选择包裹" prop="packageId">
          <el-select v-model="form.packageId" placeholder="请选择" filterable>
            <el-option v-for="item in packages" :key="item.id" :label="item.packageNo + ' - ' + item.phone" :value="item.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="异常原因" prop="reason">
          <el-select v-model="form.reason" placeholder="请选择">
            <el-option label="包裹破损" value="包裹破损"></el-option>
            <el-option label="错件" value="错件"></el-option>
            <el-option label="无人认领" value="无人认领"></el-option>
            <el-option label="其他" value="其他"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="详细描述" prop="description">
          <el-input type="textarea" v-model="form.description" rows="3"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitForm">登记</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card style="margin-top: 20px;">
      <div slot="header" class="clearfix">
        <span>异常件列表</span>
        <el-button style="float: right; padding: 3px 0" type="primary" size="small" @click="loadExceptionList">刷新</el-button>
      </div>
      <el-table :data="exceptionList" border stripe>
        <el-table-column prop="packageNo" label="包裹编号" width="150"></el-table-column>
        <el-table-column prop="phone" label="手机号" width="120"></el-table-column>
        <el-table-column prop="reason" label="异常原因" width="120"></el-table-column>
        <el-table-column prop="description" label="详细描述" min-width="200"></el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === '待处理' ? 'warning' : 'success'">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="登记时间" width="200"></el-table-column>
        <el-table-column label="操作" width="100">
          <template slot-scope="scope">
            <el-button type="primary" size="mini" @click="handleException(scope.row.id)" v-if="scope.row.status === '待处理'">处理</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'ExceptionPackage',
  data() {
    return {
      form: {
        packageId: '',
        reason: '',
        description: ''
      },
      packages: [],
      exceptionList: []
    }
  },
  mounted() {
    this.loadPackageList()
    this.loadExceptionList()
  },
  methods: {
    loadPackageList() {
      this.$http.get('/api/package/list').then(res => {
        if (res.data.success) {
          this.packages = res.data.data.filter(item => item.status === '待取件')
        }
      })
    },
    loadExceptionList() {
      this.$http.get('/api/exception/list').then(res => {
        if (res.data.success) {
          this.exceptionList = res.data.data
        }
      })
    },
    submitForm() {
      this.$http.post('/api/exception/register', this.form).then(res => {
        if (res.data.success) {
          this.$message.success('登记成功')
          this.resetForm()
          this.loadExceptionList()
        } else {
          this.$message.error(res.data.message)
        }
      })
    },
    resetForm() {
      this.$refs.form.resetFields()
    },
    handleException(id) {
      this.$http.post('/api/exception/handle/' + id).then(res => {
        if (res.data.success) {
          this.$message.success('处理成功')
          this.loadExceptionList()
        } else {
          this.$message.error(res.data.message)
        }
      })
    }
  }
}
</script>

<style scoped>
.exception-package {
  padding: 20px;
}
</style>
