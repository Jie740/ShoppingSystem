const { defineConfig } = require('@vue/cli-service')
module.exports = defineConfig({
  transpileDependencies: true
})
module.exports = {
  devServer: {
    port: 9999, // 自定义端口（例如 9999）
    open: true, // 启动后自动打开浏览器（可选）
  }
}