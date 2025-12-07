package com.example.exercise1jparelation.Service;

import com.example.exercise1jparelation.Api.ApiException;
import com.example.exercise1jparelation.Dto.AddressDTO;
import com.example.exercise1jparelation.Model.Address;
import com.example.exercise1jparelation.Model.Teacher;
import com.example.exercise1jparelation.Repository.AddressRepository;
import com.example.exercise1jparelation.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public List<Address> getAddresses(){
        return addressRepository.findAll();
    }

    public void addAddress(AddressDTO addressDTO){
        Teacher teacher = teacherRepository.findTeacherById(addressDTO.getTeacher_id());
        if(teacher == null){
            throw new ApiException("Teacher not found");
        }
        Address address = new Address(null , addressDTO.getArea(),addressDTO.getStreet(),addressDTO.getBuildingNumber(),teacher);
        addressRepository.save(address);
    }

    public void updateAddress(AddressDTO addressDTO){
        Address address = addressRepository.findAddressById(addressDTO.getTeacher_id());
        if(address == null){
            throw new ApiException("Address not found");
        }
        address.setArea(addressDTO.getArea());
        address.setStreet(addressDTO.getStreet());
        address.setBuildingNumber(addressDTO.getBuildingNumber());
        addressRepository.save(address);
    }

    public void deleteAddress(@PathVariable Integer id){
        Address address= addressRepository.findAddressById(id);
        if(address == null){
            throw new ApiException("Address not found");
        }
        addressRepository.delete(address);
    }
}
