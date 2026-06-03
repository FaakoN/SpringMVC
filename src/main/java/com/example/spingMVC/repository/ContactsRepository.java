package com.example.spingMVC.repository;

import com.example.spingMVC.mapper.ContactsRowMapper;
import com.example.spingMVC.model.Contact;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.support.DataAccessUtils;
import org.springframework.jdbc.core.ArgumentPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapperResultSetExtractor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Slf4j
@Repository
@RequiredArgsConstructor
public class ContactsRepository {
    private final JdbcTemplate jdbc;

    public List<Contact> findAll(){
        String sql = "SELECT * FROM contacts_schema.contacts";



        return jdbc.query(sql, new ContactsRowMapper());
    }

    public Contact save(Contact contact){
        contact.setId(System.currentTimeMillis());
        String sql = "INSERT INTO contacts_schema.contacts(firstName, lastName, phone, email, id) VALUES (?, ?, ?, ?, ?)";

        jdbc.update(sql, contact.getFirstName(), contact.getLastName(), contact.getPhone(), contact.getEmail(), contact.getId());

        return contact;

    }

    public Optional<Contact> findByID(Long id){
        String sql = "SELECT * FROM contacts_schema.contacts WHERE id = ?";

        Contact contact = DataAccessUtils.singleResult(
                jdbc.query(
                        sql,
                        new ArgumentPreparedStatementSetter(new Object[] {id}),
                        new RowMapperResultSetExtractor<>(new ContactsRowMapper(), 1)
                )
        );
        return Optional.ofNullable(contact);
    }

    public void deleteById(Long id){
        String sql = "DELETE FROM contacts_schema.contacts WHERE id = ?";
        jdbc.update(sql, id);

    }

    public Contact edit(Contact contact){

        Contact existedContact = findByID(contact.getId()).orElse(null);
        if (existedContact != null){
            String sql = "UPDATE contacts_schema.contacts SET firstName = ?, lastName = ?, phone = ?, email = ? WHERE id = ?";
            jdbc.update(sql, contact.getFirstName(), contact.getLastName(), contact.getPhone(), contact.getEmail(), contact.getId());
            return contact;
        }
        return null;

    }
}
