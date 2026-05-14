<template>
  <div class="statistics">
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card shadow="hover">
          <div class="stat-item">
            <i class="el-icon-box" style="font-size: 40px; color: #409EFF;"></i>
            <div class="stat-info">
              <div class="stat-number">{{ statistics.totalPackages }}</div>
              <div class="stat-label">总包裹数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover">
          <div class="stat-item">
            <i class="el-icon-time" style="font-size: 40px; color: #E6A23C;"></i>
            <div class="stat-info">
              <div class="stat-number">{{ statistics.pendingPackages }}</div>
              <div class="stat-label">待取件</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover">
          <div class="stat-item">
            <i class="el-icon-success" style="font-size: 40px; color: #67C23A;"></i>
            <div class="stat-info">
              <div class="stat-number">{{ statistics.pickedPackages }}</div>
              <div class="stat-label">已取出</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover">
          <div class="stat-item">
            <i class="el-icon-warning-outline" style="font-size: 40px; color: #F56C6C;"></i>
            <div class="stat-info">
              <div class="stat-number">{{ statistics.overduePackages }}</div>
              <div class="stat-label">超期包裹</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card>
          <div slot="header" class="clearfix">
            <span>货架占用情况</span>
          </div>
          <div class="shelf-status">
            <div class="shelf-info">
              <span class="label">已占用：</span>
              <span class="value">{{ statistics.occupiedShelves }} / {{ statistics.totalShelves }}</span>
            </div>
            <el-progress :percentage="shelfPercentage" :stroke-width="20" status="success"></el-progress>
            <div class="rate">
              占用率：<span style="color: #409EFF; font-weight: bold;">{{ statistics.shelfOccupancyRate }}</span>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <div slot="header" class="clearfix">
            <span>今日出入库</span>
          </div>
          <div class="daily-stats">
            <div class="daily-item">
              <span class="label in">今日入库</span>
              <span class="number">{{ statistics.todayIn }}</span>
            </div>
            <div class="daily-item">
              <span class="label out">今日出库</span>
              <span class="number">{{ statistics.todayOut }}</span>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <div style="margin-top: 20px; text-align: center;">
      <el-button type="primary" @click="loadData">刷新数据</el-button>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Statistics',
  data() {
    return {
      statistics: {
        totalPackages: 0,
        pendingPackages: 0,
        pickedPackages: 0,
        overduePackages: 0,
        occupiedShelves: 0,
        totalShelves: 0,
        shelfOccupancyRate: '0%',
        todayIn: 0,
        todayOut: 0
      }
    }
  },
  computed: {
    shelfPercentage() {
      if (this.statistics.totalShelves === 0) return 0
      return Math.round((this.statistics.occupiedShelves / this.statistics.totalShelves) * 100)
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    loadData() {
      this.$http.get('/api/package/statistics').then(res => {
        if (res.data.success) {
          this.statistics = res.data.data
        }
      })
    }
  }
}
</script>

<style scoped>
.statistics {
  padding: 20px;
}
.stat-item {
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px 0;
}
.stat-info {
  margin-left: 20px;
  text-align: left;
}
.stat-number {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
}
.stat-label {
  font-size: 14px;
  color: #909399;
  margin-top: 5px;
}
.shelf-status {
  padding: 20px;
}
.shelf-info {
  margin-bottom: 20px;
  text-align: center;
}
.shelf-info .label {
  font-size: 16px;
}
.shelf-info .value {
  font-size: 20px;
  font-weight: bold;
  color: #409EFF;
}
.rate {
  margin-top: 15px;
  text-align: center;
  font-size: 16px;
}
.daily-stats {
  padding: 20px;
}
.daily-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 0;
  border-bottom: 1px solid #EBEEF5;
}
.daily-item:last-child {
  border-bottom: none;
}
.label.in {
  font-size: 16px;
  color: #67C23A;
}
.label.out {
  font-size: 16px;
  color: #F56C6C;
}
.number {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}
</style>
