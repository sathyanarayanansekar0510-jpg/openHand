package com.typebot.repository;

import com.typebot.model.MemberInWorkspace;
import com.typebot.model.enums.WorkspaceRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MemberInWorkspaceRepository extends JpaRepository<MemberInWorkspace, String> {
    List<MemberInWorkspace> findByWorkspaceId(String workspaceId);
    List<MemberInWorkspace> findByUserId(String userId);
    Optional<MemberInWorkspace> findByUserIdAndWorkspaceId(String userId, String workspaceId);
    List<MemberInWorkspace> findByRole(WorkspaceRole role);
    List<MemberInWorkspace> findByWorkspaceIdAndRole(String workspaceId, WorkspaceRole role);
    boolean existsByUserIdAndWorkspaceId(String userId, String workspaceId);
    long countByWorkspaceId(String workspaceId);
    
    @Query("SELECT m FROM MemberInWorkspace m WHERE m.workspaceId = :workspaceId AND m.role IN :roles")
    List<MemberInWorkspace> findByWorkspaceIdAndRoleIn(@Param("workspaceId") String workspaceId, @Param("roles") List<WorkspaceRole> roles);
}
