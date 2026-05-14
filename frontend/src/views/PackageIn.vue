<template>
  <div class="package-in">
    <el-card>
      <div slot="header" class="clearfix">
        <span>包裹入库</span>
      </div>
      <el-form :model="form" label-width="120px" ref="form">
        <el-form-item label="包裹编号" prop="packageNo">
          <el-input v-model="form.packageNo"></el-input>
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="form.phone"></el-input>
        </el-form-item>
        <el-form-item label="快递公司" prop="courier">
          <el-select v-model="form.courier" placeholder="请选择">
            <el-option label="顺丰" value="顺丰"></el-option>
            <el-option label="圆通" value="圆通"></el-option>
            <el-option label="中通" value="中通"></el-option>
            <el-option label="韵达" value="韵达"></el-option>
            <el-option label="申通" value="申通"></el-option>
            <el-option label="其他" value="其他"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="保存天数" prop="storageDays">
          <el-input-number v-model="form.storageDays" :min="1" :max="30"></el-input-number>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitForm">入库</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-dialog title="入库成功" :visible.sync="dialogVisible" width="500px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="包裹编号">{{ result.packageNo }}</el-descriptions-item>
        <el-descriptions-item label="手机号">{{ result.phone }}</el-descriptions-item>
        <el-descriptions-item label="快递公司">{{ result.courier }}</el-descriptions-item>
        <el-descriptions-item label="货架位置">
          <el-tag type="success" size="medium">{{ result.shelfLocation }}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="取件码">
          <span style="color: #409EFF; font-weight: bold; font-size: 20px;">{{ result.pickCode }}</span>
        </el-descriptions-item>
      </el-descriptions>
      <div slot="footer" class="dialog-footer">
        <el-alert
          title="系统已自动分配货架位置"
          type="success"
          :closable="false"
          show-icon
        >
        </el-alert>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'PackageIn',
  data() {
    return {
      form: {
        packageNo: '',
        phone: '',
        courier: '',
        storageDays: 3
      },
      dialogVisible: false,
      result: {}
    }
  },
  methods: {
    submitForm() {
      this.$http.post('/api/package/in', this.form).then(res => {
        if (res.data.success) {
          this.result = res.data.data
          this.dialogVisible = true
          this.$message.success('入库成功')
        } else {
          this.$message.error(res.data.message)
        }
      }).catch(err => {
        this.$message.error('请求失败')
      })
    },
    resetForm() {
      this.$refs.form.resetFields()
    }
  }
}
</script>

<style scoped>
.package-in {
  padding: 20px;
}
</style>
