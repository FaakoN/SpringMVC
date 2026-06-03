package com.example.spingMVC.service;

import com.example.spingMVC.model.Contact;
import com.example.spingMVC.repository.ContactsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContactsService {

    private final ContactsRepository repository;

    public List<Contact> findAll(){
        return repository.findAll();
    }

    public Contact save(Contact contact){

        if (contact.getId() == null){
            return repository.save(contact);
        } else {
            return repository.edit(contact);
        }
    }


    public Contact findById(Long id){
        return repository.findByID(id).orElse(null);
    }

    public void deleteById(Long id){
        repository.deleteById(id);
    }
}
