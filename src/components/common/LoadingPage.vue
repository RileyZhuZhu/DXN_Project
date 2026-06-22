<template>
  <div class="loading">
    <img src="../../assets/image/loading.gif">
  </div>
</template>

<script>
export default {
  name: 'LoadingPage'
}
</script>

<style scoped>
.loading {
  position: fixed;
  top: 0;
  left: 0;
  z-index: 99999;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.3);
  display: flex;
  align-items: center;
  justify-content: center;
}

.loading img {
  margin: 5rem auto;
  width: 80px;
  height: 80px;
  z-index: 99999;
}
</style>
