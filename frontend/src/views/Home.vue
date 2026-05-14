<template>
  <div class="home">
    <el-row :gutter="20">
      <el-col :span="24">
        <el-card>
          <div slot="header" class="clearfix">
            <span>欢迎使用快递驿站取件系统</span>
          </div>
          <p>本系统提供包裹入库、取件、异常件处理、退回件管理和库存统计等功能。</p>
          <el-alert
            title="包裹入库时系统将自动分配货架位置（格式：行-列，如1-5），5行×10列共50个货架"
            type="info"
            :closable="false"
            show-icon
            style="margin-top: 15px;"
          >
          </el-alert>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="6">
        <el-card class="box-card" shadow="hover">
          <div class="item">
            <i class="el-icon-box" style="font-size: 40px; color: #409EFF;"></i>
            <div class="info">
              <div class="title">包裹入库</div>
              <div class="desc">自动分配货架，生成取件码</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="box-card" shadow="hover">
          <div class="item">
            <i class="el-icon-shopping-cart-full" style="font-size: 40px; color: #67C23A;"></i>
            <div class="info">
              <div class="title">用户取件</div>
              <div class="desc">校验取件码和手机号</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="box-card" shadow="hover">
          <div class="item">
            <i class="el-icon-warning" style="font-size: 40px; color: #E6A23C;"></i>
            <div class="info">
              <div class="title">异常件管理</div>
              <div class="desc">登记破损、错件、无人认领</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="box-card" shadow="hover">
          <div class="item">
            <i class="el-icon-data-line" style="font-size: 40px; color: #909399;"></i>
            <div class="info">
              <div class="title">库存统计</div>
              <div class="desc">查看货架占用率和出入库数据</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
export default {
  name: 'Home'
}
</script>

<style scoped>
.home {
  padding: 20px;
}
.item {
  text-align: center;
  padding: 20px 0;
}
.info {
  margin-top: 10px;
}
.title {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 5px;
}
.desc {
  color: #909399;
  font-size: 14px;
}
</style>
