package com.example.userclient.dto;
import com.example.client.dto.CarDTO;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserWithCarsDTO {
    private Long id;
    private String name;
    private String email;
    private List<CarDTO> cars = new ArrayList<>();
}
