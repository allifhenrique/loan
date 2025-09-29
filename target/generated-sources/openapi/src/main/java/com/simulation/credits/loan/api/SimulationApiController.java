package com.simulation.credits.loan.api;

import com.simulation.credits.loan.model.ErrorResponse;
import com.simulation.credits.loan.model.SimulationRequest;
import com.simulation.credits.loan.model.SimulationResponse;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.Generated;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-09-29T16:12:29.112373300-03:00[America/Sao_Paulo]")
@Controller
@RequestMapping("${openapi.aPISimulationCredits.base-path:}")
public class SimulationApiController implements SimulationApi {

    private final SimulationApiDelegate delegate;

    public SimulationApiController(@Autowired(required = false) SimulationApiDelegate delegate) {
        this.delegate = Optional.ofNullable(delegate).orElse(new SimulationApiDelegate() {});
    }

    @Override
    public SimulationApiDelegate getDelegate() {
        return delegate;
    }

}
