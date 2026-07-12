package com.example.crm.model;

import jakarta.persistence.*;

@Entity
@Table(name = "route53_resources")
public class Route53Resource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "domain_name")
    private String domainName;

    @Column(name = "record_type")
    private String recordType;
    
    private String value;
    private Integer ttl;

    public Route53Resource() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDomainName() { return domainName; }
    public void setDomainName(String domainName) { this.domainName = domainName; }
    public String getRecordType() { return recordType; }
    public void setRecordType(String recordType) { this.recordType = recordType; }
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
    public Integer getTtl() { return ttl; }
    public void setTtl(Integer ttl) { this.ttl = ttl; }
}