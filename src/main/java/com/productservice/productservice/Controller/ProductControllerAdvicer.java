package com.productservice.productservice.Controller;

import com.productservice.productservice.Exception.ProductNotFoundException;
import com.productservice.productservice.dtos.ExceptionDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;


// if any controller is throwing any exception then this class will get trigger and handle exception

@ControllerAdvice
public class ProductControllerAdvicer {

    @ExceptionHandler(ProductNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    private ExceptionDto handleProductNotFoundException(ProductNotFoundException productNotFoundException) {
        ExceptionDto exceptionDto=new ExceptionDto();

        exceptionDto.setMessage(productNotFoundException.getMessage());
        exceptionDto.setHttpStatus(HttpStatus.NOT_FOUND);

        return  exceptionDto;
//        return new ResponseEntity<>(
//                exceptionDto,
//                HttpStatus.NOT_FOUND
//        );

    }

    @ExceptionHandler(ArrayIndexOutOfBoundsException.class)
    private ResponseEntity<ExceptionDto> handleArrayIndexOutOfBoundsException(ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
        {
            ExceptionDto exceptionDto=new ExceptionDto();
            exceptionDto.setMessage(arrayIndexOutOfBoundsException.getMessage());
            exceptionDto.setHttpStatus(HttpStatus.NOT_FOUND);

            return new ResponseEntity<>(exceptionDto,HttpStatus.NOT_FOUND);
        }
    }

}
