<template>
  <div class="pickup">
    <el-card>
      <div slot="header" class="clearfix">
        <span>用户取件</span>
      </div>
      <el-alert
        title="请同时输入取件码和手机号进行身份验证"
        type="warning"
        :closable="false"
        show-icon
        style="margin-bottom: 20px;"
      >
      </el-alert>
      <el-form :model="form" label-width="120px" ref="form" :rules="rules">
        <el-form-item label="取件码" prop="pickCode">
          <el-input v-model="form.pickCode" maxlength="6" placeholder="请输入6位取件码"></el-input>
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="form.phone" maxlength="11" placeholder="请输入11位手机号"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitForm">取件</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-dialog title="取件成功" :visible.sync="dialogVisible" width="500px">
      <el-alert
        title="包裹状态已变更为【已取出】，货架位置已释放"
        type="success"
        :closable="false"
        show-icon
        style="margin-bottom: 15px;"
      >
      </el-alert>
      <el-descriptions :column="1" border>
        <el-descriptions-item label="包裹编号">{{ result.packageNo }}</el-descriptions-item>
        <el-descriptions-item label="手机号">{{ result.phone }}</el-descriptions-item>
        <el-descriptions-item label="快递公司">{{ result.courier }}</el-descriptions-item>
        <el-descriptions-item label="货架位置">
          <span style="text-decoration: line-through; color: #909399;">{{ result.shelfLocation }}</span>
          <el-tag type="info" size="small" style="margin-left: 8px;">已释放</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="取件状态">
          <el-tag type="success" size="medium">已取出</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="取件时间">{{ result.outTime }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'PickUp',
  data() {
    const validatePickCode = (rule, value, callback) => {
      if (!value) {
        callback(new Error('请输入取件码'))
      } else if (!/^\d{6}$/.test(value)) {
        callback(new Error('取件码必须是6位数字'))
      } else {
        callback()
      }
    }
    const validatePhone = (rule, value, callback) => {
      if (!value) {
        callback(new Error('请输入手机号'))
      } else if (!/^1[3-9]\d{9}$/.test(value)) {
        callback(new Error('请输入正确的手机号'))
      } else {
        callback()
      }
    }
    return {
      form: {
        pickCode: '',
        phone: ''
      },
      rules: {
        pickCode: [
          { required: true, validator: validatePickCode, trigger: 'blur' }
        ],
        phone: [
          { required: true, validator: validatePhone, trigger: 'blur' }
        ]
      },
      dialogVisible: false,
      result: {}
    }
  },
  methods: {
    submitForm() {
      this.$refs.form.validate((valid) => {
        if (valid) {
          this.$http.post('/api/package/pickup', this.form).then(res => {
            if (res.data.success) {
              this.result = res.data.data
              this.dialogVisible = true
              this.$message.success('取件成功')
              this.$refs.form.resetFields()
            } else {
              this.$message.error(res.data.message)
            }
          }).catch(err => {
            this.$message.error('请求失败')
          })
        } else {
          this.$message.error('请正确填写取件码和手机号')
          return false
        }
      })
    },
    resetForm() {
      this.$refs.form.resetFields()
    }
  }
}
</script>

<style scoped>
.pickup {
  padding: 20px;
}
</style>
