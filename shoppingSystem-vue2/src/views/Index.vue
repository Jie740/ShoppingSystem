<template>
  <div>
    <!-- 顶部页头栏 -->
    <el-header class="header-bar">
      <div class="header-left">随心购</div>
      <div class="header-center">
        <el-input v-model="searchText" placeholder="搜索商品" class="search-input" size="small" @keyup.enter.native="handleSearch" />
        <el-button type="primary" size="small" @click="handleSearch">搜索</el-button>
      </div>
      <div class="header-right">
  <!-- <template v-if="hasToken"> -->
  <template>
    <el-avatar :src="avatar" size="small" class="user-avatar"></el-avatar>
    <span class="username" style="margin: 0 10px;">{{ displayName }}</span>
    <el-dropdown>
      <span class="el-dropdown-link">
        <i class="el-icon-arrow-down el-icon--right"></i>
      </span>
      <el-dropdown-menu slot="dropdown">
        <el-dropdown-item @click.native="toProfile">个人中心</el-dropdown-item>
        <el-dropdown-item divided @click.native="logout">退出登录</el-dropdown-item>
      </el-dropdown-menu>
    </el-dropdown>
  </template>
  <!-- <template v-else>
    <el-button type="primary" size="small" @click="toLogin">登录</el-button>
  </template> -->
</div>

    </el-header>

    <!-- 导航栏 居中显示 -->
    <div class="nav-bar-wrapper">
      <el-menu mode="horizontal" class="nav-bar" :default-active="activeCategory" @select="handleCategoryChange">
        <el-menu-item v-for="cat in categories" :key="cat" :index="cat">{{ cat }}</el-menu-item>
      </el-menu>
    </div>

    <!-- 物品列表 -->
    <el-main>
      <el-row :gutter="20">
        <el-col :span="6" v-for="item in pagedItems" :key="item.id">
          <el-card :body-style="{ padding: '20px' }" class="item-card">
            <div class="item-title">{{ item.name }}</div>
            <div class="item-desc">{{ item.desc }}</div>
          </el-card>
        </el-col>
      </el-row>
      <div class="pagination-wrapper">
        <el-pagination
          background
          layout="prev, pager, next"
          :total="filteredItems.length"
          :page-size="pageSize"
          :current-page.sync="currentPage"
          @current-change="handlePageChange"
        />
      </div>
    </el-main>
  </div>
</template>

<script>
export default {
  name: 'Index',
  data() {
    return {
      role:'',
      nickname: '',
      shopName: '',
      avatar: '',
      searchText: '',
      userAvatar: 'https://cdn.jsdelivr.net/gh/element-plus/element-plus@2.2.30/docs/public/images/element-plus-logo.svg',
      categories: ['数码', '工业品', '服装', '家电', '家具', '鞋子', '珠宝', '食品', '美妆', '图书', '玩具', '厨具'],
      activeCategory: '数码',
      items: [],
      currentPage: 1,
      pageSize: 16 // 每页16个
    }
  },
  computed: {
    displayName() {
  // return this.role === 'user' ? this.nickname : this.shopName
},
    hasToken() {
      return !!localStorage.getItem('token')
    },
    filteredItems() {
      // 按分类和搜索过滤
      return this.items.filter(item =>
        item.category === this.activeCategory &&
        (!this.searchText || item.name.includes(this.searchText))
      )
    },
    pagedItems() {
      const start = (this.currentPage - 1) * this.pageSize
      return this.filteredItems.slice(start, start + this.pageSize)
    }
  },
  created() {
    // this.role=localStorage.getItem('role')
    // this.fetchUserInfo()
    // mock数据
    const cats = this.categories
    let id = 1
    this.items = cats.flatMap(cat =>
      Array.from({ length: 23 }, (_, i) => ({
        id: id++,
        name: `${cat}商品${i + 1}`,
        desc: `${cat}类商品描述${i + 1}`,
        category: cat
      }))
    )
  },
  methods: {

    // fetchUserInfo(){    
      // if(this.role==='user'){
      //   this.$api.getUserInfo().then(res => {
      //     if (res&& res.data) {
      //       this.nickname = res.data.nickname;
      //       this.avatar = `http://localhost:8888/user/avatar/${res.data.avatar}`;
      //     }
      //   });
      // }else if(this.role==='merchant'){
      //   this.$api.getMerchantInfo().then(res => {
      //     if (res&& res.data) {
      //       this.shopName = res.data.shopName;
      //       this.avatar = `http://localhost:8888/merchant/avatar/${res.data.avatar}`;
      //     }
      //   })
      // }
    // },
    handleSearch() {
      this.currentPage = 1
    },
    handleCategoryChange(cat) {
      this.activeCategory = cat
      this.currentPage = 1
    },
    handlePageChange(page) {
      this.currentPage = page
    },
    toProfile() {
      // if(this.role==='user'){
      //   this.$router.push("/user/info")
      // }else if(this.role==='merchant'){
      //   this.$router.push("/merchant/info")
      // }
      this.$router.push("/merchant/shop")
    },
    async logout() {
      // const result=await this.$api.loginOut()
      // if(!result.success){
      //   this.$message.error(result.msg)
      //   this.$router.push("/login")
      //   return
      // }
      // localStorage.removeItem('token')
      // localStorage.removeItem('role')
      this.$router.push('/login')
    },
    toLogin() {
      this.$router.push('/login')
    }
  }
}
</script>

<style scoped>
.header-bar {
  display: flex;
  align-items: center;
  height: 60px;
  background: #fff;
  box-shadow: 0 2px 8px #f0f1f2;
  padding: 0 40px;
}
.header-left {
  font-size: 22px;
  font-weight: bold;
  color: #409eff;
  flex: 0 0 120px;
}
.header-center {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
}
.search-input {
  width: 300px;
  margin-right: 10px;
}
.header-right {
  display: flex;
  align-items: center;
  flex: 0 0 120px;
  justify-content: flex-end;
}
.user-avatar {
  margin-right: 8px;
}
.el-dropdown-link {
  cursor: pointer;
  color: #409eff;
}
/* 导航栏居中样式 */
.nav-bar-wrapper {
  display: flex;
  justify-content: center;
  background: #fafafa;
  border-bottom: 1px solid #eee;
  margin-bottom: 20px;
}
.nav-bar {
  background: transparent;
  border-bottom: none;
}
.item-card {
  margin-bottom: 20px;
}
.item-title {
  font-weight: bold;
  font-size: 16px;
  margin-bottom: 8px;
}
.item-desc {
  color: #888;
  font-size: 13px;
}
.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin: 30px 0 0 0;
}
</style>