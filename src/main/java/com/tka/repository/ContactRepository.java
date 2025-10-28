package com.tka.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tka.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Integer> {




}
