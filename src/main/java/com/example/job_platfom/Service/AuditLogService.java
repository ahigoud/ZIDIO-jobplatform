package com.example.job_platfom.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.job_platfom.DTO.AuditLogDTO;
import com.example.job_platfom.Entity.AuditLog;
import com.example.job_platfom.Repository.AuditLogRepo;

@Service
public class AuditLogService {
	
	@Autowired
	private AuditLogRepo auditLogRepo;
	
	public String logAction(AuditLogDTO dto) {
		AuditLog log=new AuditLog();
		
		log.setId(dto.id);
		log.setActor(dto.actor);
		log.setAction(dto.action);
		log.setTimeStamp(dto.timeStamp);
		log.setTarget(dto.target);
		auditLogRepo.save(log);
		return "Audit Log Saved";
	}
	
	public List<AuditLogDTO>getLogByModule(String module){
		return auditLogRepo.findByModule(module).stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	public List<AuditLogDTO>getLogByActor(String actor){
		return auditLogRepo.findByActor(actor).stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	private AuditLogDTO mapToDTO(AuditLog log) {
		AuditLogDTO dto=new AuditLogDTO();
		dto.setId(log.getId());
		dto.setActor(log.getActor());
		dto.setAction(log.getAction());
		dto.setTimeStamp(log.getTimeStamp());
		dto.setTarget(log.getTarget());
		
		return dto;
		
	}

}
