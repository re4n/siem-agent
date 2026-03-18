package com.re4n.siem_agent;

import com.re4n.siem_agent.enums.Action;
import com.re4n.siem_agent.enums.Category;
import com.re4n.siem_agent.enums.Severity;
import com.re4n.siem_agent.model.LogEventDTO;
import com.re4n.siem_agent.service.LogSender;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LogSender sender = new LogSender();
        LogEventDTO test = new LogEventDTO();
        test.setTimeStamp("2026-03-17-21:22-Tue");
        test.setHostName("RROUXINOL-MACPRO");
        test.setIpAddress("127.1.1.1");
        test.setSource("MacOS");
        test.setCategory(Category.AUTH);
        test.setSeverity(Severity.WARNING);
        test.setAction(Action.LOGIN_ATTEMPT);
        test.setMessage("Login attempt 1 - Possible brute force or unusual location");

        test.setProcessId(313L);
        test.setProcessName("sshd");

        test.setSourceIp("192.168.1.103");
        test.setDestinationPort(22);
        test.setMacAddress("00:1A:2B:3C:4D:5E");

        sender.send(test);
    }
    }