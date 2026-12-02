package com.fast.system.service;

import com.fast.system.domain.Role;

import java.util.List;

/**
 * 角色 Service 接口类
 */
public interface IRoleService {
    /**
     * 查询角色列表
     * @return
     */
    List<Role> selectRoleList(Role role);

    /**
     * 根据角色ID查询角色信息
     * @param roleId 角色ID
      * @return 角色信息
     */
    Role selectRoleById(Long roleId);

    /**
     * 根据角色ID集合批量查询角色
     * @param roleIds 角色ID集合，null 或空集合返回空列表
     * @return 角色列表
     */
    List<Role> selectRolesByIds(List<Long> roleIds);
    /**
     * 新增角色信息
     * @param role 角色信息
     * @return 结果
     */
    int insertRole(Role role);
    /**
     * 修改角色信息
     * @param role 角色信息
     * @return 结果
     */
    int updateRole(Role role);
    /**
     * 删除角色信息
     * @param roleIds 角色ID
     * @return 结果
     */
    int deleteRoleByRoleIds(Long[] roleIds);
}
