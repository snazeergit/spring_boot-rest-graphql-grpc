package com.example.employees.grpc;

import com.example.employees.common.EmployeeInput;
import com.example.employees.common.EmployeeService;
import com.example.employees.grpc.proto.DeleteEmployeeResponse;
import com.example.employees.grpc.proto.Employee;
import com.example.employees.grpc.proto.EmployeeId;
import com.example.employees.grpc.proto.EmployeeServiceGrpc;
import com.example.employees.grpc.proto.Empty;
import com.example.employees.grpc.proto.ListEmployeesResponse;
import com.example.employees.grpc.proto.UpdateEmployeeRequest;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

import java.math.BigDecimal;

@GrpcService
public class EmployeeGrpcService extends EmployeeServiceGrpc.EmployeeServiceImplBase {
    private final EmployeeService employees;
    public EmployeeGrpcService(EmployeeService employees) { this.employees = employees; }

    @Override public void listEmployees(Empty request, StreamObserver<ListEmployeesResponse> observer) {
        ListEmployeesResponse.Builder response = ListEmployeesResponse.newBuilder();
        employees.findAll().forEach(employee -> response.addEmployees(toProto(employee)));
        observer.onNext(response.build()); observer.onCompleted();
    }
    @Override public void getEmployee(EmployeeId request, StreamObserver<Employee> observer) {
        employees.findById(request.getId()).ifPresentOrElse(employee -> { observer.onNext(toProto(employee)); observer.onCompleted(); },
                () -> observer.onError(Status.NOT_FOUND.withDescription("Employee " + request.getId() + " not found").asRuntimeException()));
    }
    @Override public void createEmployee(com.example.employees.grpc.proto.EmployeeInput request, StreamObserver<Employee> observer) {
        try { observer.onNext(toProto(employees.create(fromProto(request)))); observer.onCompleted(); }
        catch (IllegalArgumentException e) { observer.onError(Status.INVALID_ARGUMENT.withDescription(e.getMessage()).asRuntimeException()); }
    }
    @Override public void updateEmployee(UpdateEmployeeRequest request, StreamObserver<Employee> observer) {
        try {
            employees.update(request.getId(), fromProto(request.getEmployee())).ifPresentOrElse(employee -> { observer.onNext(toProto(employee)); observer.onCompleted(); },
                    () -> observer.onError(Status.NOT_FOUND.withDescription("Employee " + request.getId() + " not found").asRuntimeException()));
        } catch (IllegalArgumentException e) { observer.onError(Status.INVALID_ARGUMENT.withDescription(e.getMessage()).asRuntimeException()); }
    }
    @Override public void deleteEmployee(EmployeeId request, StreamObserver<DeleteEmployeeResponse> observer) {
        if (!employees.delete(request.getId())) { observer.onError(Status.NOT_FOUND.withDescription("Employee " + request.getId() + " not found").asRuntimeException()); return; }
        observer.onNext(DeleteEmployeeResponse.newBuilder().setDeleted(true).build()); observer.onCompleted();
    }
    private Employee toProto(com.example.employees.common.Employee value) {
        return Employee.newBuilder().setId(value.getId()).setFirstName(value.getFirstName()).setLastName(value.getLastName()).setEmail(value.getEmail()).setDepartment(value.getDepartment()).setSalary(value.getSalary().doubleValue()).build();
    }
    private EmployeeInput fromProto(com.example.employees.grpc.proto.EmployeeInput value) {
        return new EmployeeInput(value.getFirstName(), value.getLastName(), value.getEmail(), value.getDepartment(), BigDecimal.valueOf(value.getSalary()));
    }
}
