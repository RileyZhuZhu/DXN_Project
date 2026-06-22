<template>
  <div class="database-statistics">
    <div class="info-title">{{ title }}</div>
    <div class="database-statistics-card-container">
      <div class="database-statistics-card card-1">
        <div class="card-text">
          <div class="card-title">文献数据</div>
          <div class="card-number">{{ statisticsData.literatureNum }}</div>
        </div>
        <svg-icon icon-class="literature"></svg-icon>
      </div>
      <div class="database-statistics-card card-2">
        <div class="card-text">
          <div class="card-title">专利数据</div>
          <div class="card-number">{{ statisticsData.retrievePatentNum }}</div>
        </div>
        <svg-icon icon-class="patent"></svg-icon>
      </div>
      <div class="database-statistics-card card-3">
        <div class="card-text">
          <div class="card-title">装备数据</div>
          <div class="card-number">{{ statisticsData.equipmentNum }}</div>
        </div>
        <svg-icon
          icon-class="equipment"
          style="font-size: 66px"
        ></svg-icon>
      </div>
      <div class="database-statistics-card card-4">
        <div class="card-text">
          <div class="card-title">编制数据</div>
          <div class="card-number">{{ statisticsData.battleframearmNum }}</div>
        </div>
        <svg-icon icon-class="compile"></svg-icon>
      </div>
      <div class="database-statistics-card card-5">
        <div class="card-text">
          <div class="card-title">部署数据</div>
          <div class="card-number">{{ statisticsData.hostedrecordsNum }}</div>
        </div>
        <svg-icon
          icon-class="educt"
          style="font-size: 74px"
        ></svg-icon>
      </div>
    </div>
  </div>
</template>

<script>
import { intelligenceDataCount } from "@/api/specialTopicIndex";

export default {
  name: "index",
  props: {
    title: {
      type: String,
      required: true
    }
  },
  data() {
    return {
      // 2025/12/16, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 数据库统计数据
      statisticsData: {},
    }
  },
  mounted() {
    this.getStatisticsData();
  },
  methods: {
    async getStatisticsData() {
      const response = await intelligenceDataCount()
      if (response.code !== 200) return this.$message.error(response.message)
      this.statisticsData = { ...response.obj }
    }
  },
}
</script>

<style
  scoped
  lang="scss"
>
.database-statistics {
  width: 100%;
}
</style>
