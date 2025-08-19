package com.dco.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import org.springframework.boot.context.properties.bind.DefaultValue;

@Data
@Entity
public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String first_name;
    private String middle_name;
    private String last_name;
    private String gender;
    private String dob;
    private String email;
    private String phone;
    private String pan_card;
    private boolean email_verified;
    private boolean phone_verified;
    private boolean pancard_verified;

    @Lob
    @Column(name = "aadhar_card_docs", columnDefinition = "LONGBLOB")
    private byte[] aadhar_card_docs;

    @Lob
    @Column(name = "pancard_docs", columnDefinition = "LONGBLOB")
    private byte[] pancard_docs;

    @Lob
    @Column(name = "signature_docs", columnDefinition = "LONGBLOB")
    private byte[] signature_docs;

    @Lob
    @Column(name = "aaddress_verification_docs", columnDefinition = "LONGBLOB")
    private byte[] aaddress_verification_docs;

    private boolean staus;
    private int user_id;


}
