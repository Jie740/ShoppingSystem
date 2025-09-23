package com.clj.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import com.clj.domain.dto.MerchantRegisterDto;
import com.clj.domain.pojo.Merchant;
import com.clj.domain.pojo.User;
import com.clj.mapper.MerchantMapper;
import com.clj.service.MerchantService;
import com.clj.utils.Result;
import com.clj.utils.UserHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;

import static com.clj.domain.constants.AvatarPathConstants.MERCHANT_AVATAR_PATH;

/**
* @author j
* @description 针对表【merchant】的数据库操作Service实现
* @createDate 2025-07-28 00:16:22
*/
@Service
public class MerchantServiceImpl extends ServiceImpl<MerchantMapper, Merchant>
    implements MerchantService{
    @Override
    public Result add(MerchantRegisterDto merchantRegisterDto) {
        Merchant check = lambdaQuery().eq(Merchant::getUsername, merchantRegisterDto.getUsername()).one();
        if(check!=null){
            return Result.fail("添加失败,该用户名已存在");
        }
        Merchant merchant = BeanUtil.copyProperties(merchantRegisterDto, Merchant.class);
        return save(merchant)?Result.ok():Result.fail("添加失败");
    }

    @Override
    public Result getUserInfo(HttpServletRequest request, HttpServletResponse response) {
        Long merchantId = UserHolder.getUserId();
//        获取用户信息
        Merchant merchant = lambdaQuery()
                .eq(Merchant::getMerchantId, merchantId)
                .one();
        // 检查是否有新 token
        String newToken = (String) request.getAttribute("newToken");
        if (newToken != null) {
            response.setHeader("New-Token", newToken); // 让前端知道需要替换 token
        }
        return Result.ok(merchant);
    }

    @Override
    public Result avatarUpload(MultipartFile avatar){
        String destinationDir=MERCHANT_AVATAR_PATH;
        String originalFilename = avatar.getOriginalFilename();
        File destinationPath = new File(destinationDir, originalFilename);
        try{
//             确保上传目录存在
            File destinationDirFile = new File(destinationDir);
            if(!destinationDirFile.exists()){
                destinationDirFile.mkdirs();
            }
            avatar.transferTo(destinationPath);
            Long userId = UserHolder.getUserId();
            boolean result = lambdaUpdate()
                    .eq(Merchant::getMerchantId, userId)
                    .set(Merchant::getAvatar, originalFilename)
                    .update();
            if(result){
                return Result.ok(originalFilename);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return Result.fail("上传失败");
    }

    @Override
    public Result updateShopName(String shopName) {
        boolean result = lambdaUpdate()
                .eq(Merchant::getMerchantId, UserHolder.getUserId())
                .set(Merchant::getShopName, shopName)
                .update();
        if(result){
            return Result.ok(shopName);
        }
        return Result.fail("修改失败");
    }

    @Override
    public Result updatePhone(String phone) {
        boolean result = Db.lambdaUpdate(User.class)
                .eq(User::getUserId, UserHolder.getUserId())
                .set(User::getPhone, phone)
                .update();
        if(result){
            return Result.ok(phone);
        }
        return Result.fail("修改失败");
    }

}




