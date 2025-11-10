package com.xdq.springbootinit.service.impl.inner;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xdq.springbootinit.common.ErrorCode;
import com.xdq.springbootinit.exception.BusinessException;
import com.xdq.springbootinit.mapper.UserMapper;
import com.xdq.xdqapicommon.service.model.entity.User;
import com.xdq.xdqapicommon.service.service.InnerUserService;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;

import javax.annotation.Resource;

@DubboService
public class InnerUserServiceImpl implements InnerUserService {

    @Resource
    private UserMapper userMapper;

    /**
     * 实现接口中的getInvokeUser方法，用于根据密钥获取内部用户信息
     * @param accessKey 密钥
     * @return 内部用户信息，如果找不到匹配的用户则返回null
     * @throws BusinessException 如果密钥为空则抛出参数错误异常
     */
    @Override
    public User getInvokeUser(String accessKey) {
        if(StringUtils.isAnyBlank(accessKey)){
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }

        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("accessKey", accessKey);

        return userMapper.selectOne(queryWrapper);
    }
}
