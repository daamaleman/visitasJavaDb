package models;

import java.time.LocalDateTime;

public class Visita {
    private Long id;
    private String visitorName;
    private String visitorDocument;
    private String visitorEmail;
    private String hostName;
    private String reason;
    private LocalDateTime visitEntry;
    private LocalDateTime visitExit;

    public Visita() {}

    public Visita(String visitorName, String visitorDocument, String visitorEmail, String hostName, String reason) {
        this.visitorName = visitorName;
        this.visitorDocument = visitorDocument;
        this.visitorEmail = visitorEmail;
        this.hostName = hostName;
        this.reason = reason;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVisitorName() {
        return visitorName;
    }

    public void setVisitorName(String visitorName) {
        this.visitorName = visitorName;
    }

    public String getVisitorDocument() {
        return visitorDocument;
    }

    public void setVisitorDocument(String visitorDocument) {
        this.visitorDocument = visitorDocument;
    }

    public String getVisitorEmail() {
        return visitorEmail;
    }

    public void setVisitorEmail(String visitorEmail) {
        this.visitorEmail = visitorEmail;
    }

    public String getHostName() {
        return hostName;
    }

    public void setHostName(String hostName) {
        this.hostName = hostName;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDateTime getVisitEntry() {
        return visitEntry;
    }

    public void setVisitEntry(LocalDateTime visitEntry) {
        this.visitEntry = visitEntry;
    }

    public LocalDateTime getVisitExit() {
        return visitExit;
    }

    public void setVisitExit(LocalDateTime visitExit) {
        this.visitExit = visitExit;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Visita{");
        sb.append("visitorName=").append(visitorName).append('\'');
        sb.append("visitorDocument=").append(visitorDocument).append('\'');
        sb.append("reason=").append(reason).append('\'');
        sb.append("visitEntry=").append(visitEntry).append('\'');
        sb.append("visitExit=").append(visitExit).append('\'');

        return sb.toString();
    }
}






