<template>
  <div id="app">
    <el-container>
      <el-aside width="200px" style="background-color: #2f4050; height: 100vh;">
        <el-menu
          default-active="0"
          class="el-menu-vertical"
          router
          background-color="#2f4050"
          text-color="#fff"
          active-text-color="#ffd04b"
        >
          <el-menu-item index="/">
            <i class="el-icon-s-home"></i>
            <span>首页</span>
          </el-menu-item>
          <el-menu-item index="/package-in">
            <i class="el-icon-box"></i>
            <span>包裹入库</span>
          </el-menu-item>
          <el-menu-item index="/pickup">
            <i class="el-icon-shopping-cart-full"></i>
            <span>用户取件</span>
          </el-menu-item>
          <el-menu-item index="/package-list">
            <i class="el-icon-s-unfold"></i>
            <span>包裹列表</span>
          </el-menu-item>
          <el-menu-item index="/exception">
            <i class="el-icon-warning"></i>
            <span>异常件管理</span>
          </el-menu-item>
          <el-menu-item index="/return">
            <i class="el-icon-sell"></i>
            <span>退回件管理</span>
          </el-menu-item>
          <el-menu-item index="/statistics">
            <i class="el-icon-data-line"></i>
            <span>库存统计</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      <el-container>
        <el-header style="background-color: #fff; border-bottom: 1px solid #e6e6e6; padding: 0 20px;">
          <h2 style="margin: 0; line-height: 60px;">快递驿站取件系统</h2>
        </el-header>
        <el-main style="background-color: #f3f3f4;">
          <router-view/>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script>
export default {
  name: 'App'
}
</script>

<style>
#app {
  font-family: 'Avenir', Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
}
</style>
