<template>
  <div class="app-container">
    <iframe
      ref="htmlIframe"
      class="html-iframe"
      frameborder="0"
      :src="iframeSrc"
    ></iframe>
  </div>
</template>

<script>
export default {
  name: "index",
  data() {
    return {
      iframeSrc: ""
    };
  },
  methods: {
    getHtml() {
      this.iframeSrc = "/techPointAnalysis/html/graph.html";
    },
  },
  mounted() {
    this.getHtml();
  },
};
</script>

<style scoped>
.app-container {
  height: 100%;
  width: 100%;
  display: flex;
  flex-direction: column;
}

.html-iframe {
  flex: 1;
  width: 100%;
  border: none;
  min-height: 600px;
}
</style>
