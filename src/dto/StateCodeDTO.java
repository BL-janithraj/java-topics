package dto;


import com.opencsv.bean.CsvBindByName;

public class StateCodeDTO {

    @CsvBindByName(column = "StateName")
    public String stateName;




    @CsvBindByName(column = "StateCode")

    public String stateCode;
}

