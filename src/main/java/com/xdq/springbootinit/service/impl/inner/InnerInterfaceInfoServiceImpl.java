package com.xdq.springbootinit.service.impl.inner;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xdq.springbootinit.common.ErrorCode;
import com.xdq.springbootinit.exception.BusinessException;
import com.xdq.springbootinit.mapper.InterfaceInfoMapper;
import com.xdq.xdqapicommon.service.model.entity.InterfaceInfo;
import com.xdq.xdqapicommon.service.service.InnerInterfaceInfoService;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;

import javax.annotation.Resource;

@DubboService
public class InnerInterfaceInfoServiceImpl implements InnerInterfaceInfoService {

    @Resource
    private InterfaceInfoMapper interfaceInfoMapper;

    /**
     * 实现接口中的getInterfaceInfo方法，用于根据path和method获取接口信息
     *
     * @param path 请求url
     * @param method 请求方法
     * @return 内部接口信息，如果找不到匹配的接口则返回null
     * @throws BusinessException 如果path或method为空则抛出参数错误异常
     */
    @Override
    public InterfaceInfo getInterfaceInfo(String path, String method) {
        if (StringUtils.isAnyBlank(path, method)){
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }

        QueryWrapper<InterfaceInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("url", path).eq("method", method);

        return interfaceInfoMapper.selectOne(queryWrapper);
    }
}
