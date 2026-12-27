package com.example.employees.grpc.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.68.1)",
    comments = "Source: employee.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class EmployeeServiceGrpc {

  private EmployeeServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "employee.EmployeeService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.example.employees.grpc.proto.Empty,
      com.example.employees.grpc.proto.ListEmployeesResponse> getListEmployeesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListEmployees",
      requestType = com.example.employees.grpc.proto.Empty.class,
      responseType = com.example.employees.grpc.proto.ListEmployeesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.example.employees.grpc.proto.Empty,
      com.example.employees.grpc.proto.ListEmployeesResponse> getListEmployeesMethod() {
    io.grpc.MethodDescriptor<com.example.employees.grpc.proto.Empty, com.example.employees.grpc.proto.ListEmployeesResponse> getListEmployeesMethod;
    if ((getListEmployeesMethod = EmployeeServiceGrpc.getListEmployeesMethod) == null) {
      synchronized (EmployeeServiceGrpc.class) {
        if ((getListEmployeesMethod = EmployeeServiceGrpc.getListEmployeesMethod) == null) {
          EmployeeServiceGrpc.getListEmployeesMethod = getListEmployeesMethod =
              io.grpc.MethodDescriptor.<com.example.employees.grpc.proto.Empty, com.example.employees.grpc.proto.ListEmployeesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListEmployees"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.employees.grpc.proto.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.employees.grpc.proto.ListEmployeesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new EmployeeServiceMethodDescriptorSupplier("ListEmployees"))
              .build();
        }
      }
    }
    return getListEmployeesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.example.employees.grpc.proto.EmployeeId,
      com.example.employees.grpc.proto.Employee> getGetEmployeeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetEmployee",
      requestType = com.example.employees.grpc.proto.EmployeeId.class,
      responseType = com.example.employees.grpc.proto.Employee.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.example.employees.grpc.proto.EmployeeId,
      com.example.employees.grpc.proto.Employee> getGetEmployeeMethod() {
    io.grpc.MethodDescriptor<com.example.employees.grpc.proto.EmployeeId, com.example.employees.grpc.proto.Employee> getGetEmployeeMethod;
    if ((getGetEmployeeMethod = EmployeeServiceGrpc.getGetEmployeeMethod) == null) {
      synchronized (EmployeeServiceGrpc.class) {
        if ((getGetEmployeeMethod = EmployeeServiceGrpc.getGetEmployeeMethod) == null) {
          EmployeeServiceGrpc.getGetEmployeeMethod = getGetEmployeeMethod =
              io.grpc.MethodDescriptor.<com.example.employees.grpc.proto.EmployeeId, com.example.employees.grpc.proto.Employee>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetEmployee"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.employees.grpc.proto.EmployeeId.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.employees.grpc.proto.Employee.getDefaultInstance()))
              .setSchemaDescriptor(new EmployeeServiceMethodDescriptorSupplier("GetEmployee"))
              .build();
        }
      }
    }
    return getGetEmployeeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.example.employees.grpc.proto.EmployeeInput,
      com.example.employees.grpc.proto.Employee> getCreateEmployeeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateEmployee",
      requestType = com.example.employees.grpc.proto.EmployeeInput.class,
      responseType = com.example.employees.grpc.proto.Employee.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.example.employees.grpc.proto.EmployeeInput,
      com.example.employees.grpc.proto.Employee> getCreateEmployeeMethod() {
    io.grpc.MethodDescriptor<com.example.employees.grpc.proto.EmployeeInput, com.example.employees.grpc.proto.Employee> getCreateEmployeeMethod;
    if ((getCreateEmployeeMethod = EmployeeServiceGrpc.getCreateEmployeeMethod) == null) {
      synchronized (EmployeeServiceGrpc.class) {
        if ((getCreateEmployeeMethod = EmployeeServiceGrpc.getCreateEmployeeMethod) == null) {
          EmployeeServiceGrpc.getCreateEmployeeMethod = getCreateEmployeeMethod =
              io.grpc.MethodDescriptor.<com.example.employees.grpc.proto.EmployeeInput, com.example.employees.grpc.proto.Employee>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateEmployee"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.employees.grpc.proto.EmployeeInput.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.employees.grpc.proto.Employee.getDefaultInstance()))
              .setSchemaDescriptor(new EmployeeServiceMethodDescriptorSupplier("CreateEmployee"))
              .build();
        }
      }
    }
    return getCreateEmployeeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.example.employees.grpc.proto.UpdateEmployeeRequest,
      com.example.employees.grpc.proto.Employee> getUpdateEmployeeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateEmployee",
      requestType = com.example.employees.grpc.proto.UpdateEmployeeRequest.class,
      responseType = com.example.employees.grpc.proto.Employee.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.example.employees.grpc.proto.UpdateEmployeeRequest,
      com.example.employees.grpc.proto.Employee> getUpdateEmployeeMethod() {
    io.grpc.MethodDescriptor<com.example.employees.grpc.proto.UpdateEmployeeRequest, com.example.employees.grpc.proto.Employee> getUpdateEmployeeMethod;
    if ((getUpdateEmployeeMethod = EmployeeServiceGrpc.getUpdateEmployeeMethod) == null) {
      synchronized (EmployeeServiceGrpc.class) {
        if ((getUpdateEmployeeMethod = EmployeeServiceGrpc.getUpdateEmployeeMethod) == null) {
          EmployeeServiceGrpc.getUpdateEmployeeMethod = getUpdateEmployeeMethod =
              io.grpc.MethodDescriptor.<com.example.employees.grpc.proto.UpdateEmployeeRequest, com.example.employees.grpc.proto.Employee>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateEmployee"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.employees.grpc.proto.UpdateEmployeeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.employees.grpc.proto.Employee.getDefaultInstance()))
              .setSchemaDescriptor(new EmployeeServiceMethodDescriptorSupplier("UpdateEmployee"))
              .build();
        }
      }
    }
    return getUpdateEmployeeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.example.employees.grpc.proto.EmployeeId,
      com.example.employees.grpc.proto.DeleteEmployeeResponse> getDeleteEmployeeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteEmployee",
      requestType = com.example.employees.grpc.proto.EmployeeId.class,
      responseType = com.example.employees.grpc.proto.DeleteEmployeeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.example.employees.grpc.proto.EmployeeId,
      com.example.employees.grpc.proto.DeleteEmployeeResponse> getDeleteEmployeeMethod() {
    io.grpc.MethodDescriptor<com.example.employees.grpc.proto.EmployeeId, com.example.employees.grpc.proto.DeleteEmployeeResponse> getDeleteEmployeeMethod;
    if ((getDeleteEmployeeMethod = EmployeeServiceGrpc.getDeleteEmployeeMethod) == null) {
      synchronized (EmployeeServiceGrpc.class) {
        if ((getDeleteEmployeeMethod = EmployeeServiceGrpc.getDeleteEmployeeMethod) == null) {
          EmployeeServiceGrpc.getDeleteEmployeeMethod = getDeleteEmployeeMethod =
              io.grpc.MethodDescriptor.<com.example.employees.grpc.proto.EmployeeId, com.example.employees.grpc.proto.DeleteEmployeeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteEmployee"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.employees.grpc.proto.EmployeeId.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.employees.grpc.proto.DeleteEmployeeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new EmployeeServiceMethodDescriptorSupplier("DeleteEmployee"))
              .build();
        }
      }
    }
    return getDeleteEmployeeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static EmployeeServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EmployeeServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EmployeeServiceStub>() {
        @java.lang.Override
        public EmployeeServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EmployeeServiceStub(channel, callOptions);
        }
      };
    return EmployeeServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static EmployeeServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EmployeeServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EmployeeServiceBlockingStub>() {
        @java.lang.Override
        public EmployeeServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EmployeeServiceBlockingStub(channel, callOptions);
        }
      };
    return EmployeeServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static EmployeeServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EmployeeServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EmployeeServiceFutureStub>() {
        @java.lang.Override
        public EmployeeServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EmployeeServiceFutureStub(channel, callOptions);
        }
      };
    return EmployeeServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void listEmployees(com.example.employees.grpc.proto.Empty request,
        io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.ListEmployeesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListEmployeesMethod(), responseObserver);
    }

    /**
     */
    default void getEmployee(com.example.employees.grpc.proto.EmployeeId request,
        io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.Employee> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetEmployeeMethod(), responseObserver);
    }

    /**
     */
    default void createEmployee(com.example.employees.grpc.proto.EmployeeInput request,
        io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.Employee> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateEmployeeMethod(), responseObserver);
    }

    /**
     */
    default void updateEmployee(com.example.employees.grpc.proto.UpdateEmployeeRequest request,
        io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.Employee> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateEmployeeMethod(), responseObserver);
    }

    /**
     */
    default void deleteEmployee(com.example.employees.grpc.proto.EmployeeId request,
        io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.DeleteEmployeeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteEmployeeMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service EmployeeService.
   */
  public static abstract class EmployeeServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return EmployeeServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service EmployeeService.
   */
  public static final class EmployeeServiceStub
      extends io.grpc.stub.AbstractAsyncStub<EmployeeServiceStub> {
    private EmployeeServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EmployeeServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EmployeeServiceStub(channel, callOptions);
    }

    /**
     */
    public void listEmployees(com.example.employees.grpc.proto.Empty request,
        io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.ListEmployeesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListEmployeesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getEmployee(com.example.employees.grpc.proto.EmployeeId request,
        io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.Employee> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetEmployeeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createEmployee(com.example.employees.grpc.proto.EmployeeInput request,
        io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.Employee> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateEmployeeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateEmployee(com.example.employees.grpc.proto.UpdateEmployeeRequest request,
        io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.Employee> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateEmployeeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteEmployee(com.example.employees.grpc.proto.EmployeeId request,
        io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.DeleteEmployeeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteEmployeeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service EmployeeService.
   */
  public static final class EmployeeServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<EmployeeServiceBlockingStub> {
    private EmployeeServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EmployeeServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EmployeeServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.example.employees.grpc.proto.ListEmployeesResponse listEmployees(com.example.employees.grpc.proto.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListEmployeesMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.example.employees.grpc.proto.Employee getEmployee(com.example.employees.grpc.proto.EmployeeId request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetEmployeeMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.example.employees.grpc.proto.Employee createEmployee(com.example.employees.grpc.proto.EmployeeInput request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateEmployeeMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.example.employees.grpc.proto.Employee updateEmployee(com.example.employees.grpc.proto.UpdateEmployeeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateEmployeeMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.example.employees.grpc.proto.DeleteEmployeeResponse deleteEmployee(com.example.employees.grpc.proto.EmployeeId request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteEmployeeMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service EmployeeService.
   */
  public static final class EmployeeServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<EmployeeServiceFutureStub> {
    private EmployeeServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EmployeeServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EmployeeServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.example.employees.grpc.proto.ListEmployeesResponse> listEmployees(
        com.example.employees.grpc.proto.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListEmployeesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.example.employees.grpc.proto.Employee> getEmployee(
        com.example.employees.grpc.proto.EmployeeId request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetEmployeeMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.example.employees.grpc.proto.Employee> createEmployee(
        com.example.employees.grpc.proto.EmployeeInput request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateEmployeeMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.example.employees.grpc.proto.Employee> updateEmployee(
        com.example.employees.grpc.proto.UpdateEmployeeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateEmployeeMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.example.employees.grpc.proto.DeleteEmployeeResponse> deleteEmployee(
        com.example.employees.grpc.proto.EmployeeId request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteEmployeeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_EMPLOYEES = 0;
  private static final int METHODID_GET_EMPLOYEE = 1;
  private static final int METHODID_CREATE_EMPLOYEE = 2;
  private static final int METHODID_UPDATE_EMPLOYEE = 3;
  private static final int METHODID_DELETE_EMPLOYEE = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_EMPLOYEES:
          serviceImpl.listEmployees((com.example.employees.grpc.proto.Empty) request,
              (io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.ListEmployeesResponse>) responseObserver);
          break;
        case METHODID_GET_EMPLOYEE:
          serviceImpl.getEmployee((com.example.employees.grpc.proto.EmployeeId) request,
              (io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.Employee>) responseObserver);
          break;
        case METHODID_CREATE_EMPLOYEE:
          serviceImpl.createEmployee((com.example.employees.grpc.proto.EmployeeInput) request,
              (io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.Employee>) responseObserver);
          break;
        case METHODID_UPDATE_EMPLOYEE:
          serviceImpl.updateEmployee((com.example.employees.grpc.proto.UpdateEmployeeRequest) request,
              (io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.Employee>) responseObserver);
          break;
        case METHODID_DELETE_EMPLOYEE:
          serviceImpl.deleteEmployee((com.example.employees.grpc.proto.EmployeeId) request,
              (io.grpc.stub.StreamObserver<com.example.employees.grpc.proto.DeleteEmployeeResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getListEmployeesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.example.employees.grpc.proto.Empty,
              com.example.employees.grpc.proto.ListEmployeesResponse>(
                service, METHODID_LIST_EMPLOYEES)))
        .addMethod(
          getGetEmployeeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.example.employees.grpc.proto.EmployeeId,
              com.example.employees.grpc.proto.Employee>(
                service, METHODID_GET_EMPLOYEE)))
        .addMethod(
          getCreateEmployeeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.example.employees.grpc.proto.EmployeeInput,
              com.example.employees.grpc.proto.Employee>(
                service, METHODID_CREATE_EMPLOYEE)))
        .addMethod(
          getUpdateEmployeeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.example.employees.grpc.proto.UpdateEmployeeRequest,
              com.example.employees.grpc.proto.Employee>(
                service, METHODID_UPDATE_EMPLOYEE)))
        .addMethod(
          getDeleteEmployeeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.example.employees.grpc.proto.EmployeeId,
              com.example.employees.grpc.proto.DeleteEmployeeResponse>(
                service, METHODID_DELETE_EMPLOYEE)))
        .build();
  }

  private static abstract class EmployeeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    EmployeeServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.example.employees.grpc.proto.EmployeeApiProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("EmployeeService");
    }
  }

  private static final class EmployeeServiceFileDescriptorSupplier
      extends EmployeeServiceBaseDescriptorSupplier {
    EmployeeServiceFileDescriptorSupplier() {}
  }

  private static final class EmployeeServiceMethodDescriptorSupplier
      extends EmployeeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    EmployeeServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (EmployeeServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new EmployeeServiceFileDescriptorSupplier())
              .addMethod(getListEmployeesMethod())
              .addMethod(getGetEmployeeMethod())
              .addMethod(getCreateEmployeeMethod())
              .addMethod(getUpdateEmployeeMethod())
              .addMethod(getDeleteEmployeeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
