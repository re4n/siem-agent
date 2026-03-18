package com.re4n.siem_agent.model;

import com.re4n.siem_agent.enums.Action;
import com.re4n.siem_agent.enums.Category;
import com.re4n.siem_agent.enums.Severity;
import lombok.Data;

@Data
public class LogEventDTO {
    // -- Identifier
    private String timeStamp;
    private String hostName;
    private String ipAddress;
    private String source;

    // -- Classification
    private Category category;
    private Severity severity;
    private Action action;

    // -- Context
    private String message;

    // -- User
    private String userId;
    private String userDomain;

    // -- Forensic
    private Long processId;
    private String processName;

    // -- Conectivity
    private String sourceIp;
    private Integer destinationPort;
    private String macAddress;
}
