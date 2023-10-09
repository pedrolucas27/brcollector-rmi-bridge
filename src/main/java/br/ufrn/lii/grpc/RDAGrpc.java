package br.ufrn.lii.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;
import static io.grpc.stub.ClientCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ClientCalls.asyncClientStreamingCall;
import static io.grpc.stub.ClientCalls.asyncServerStreamingCall;
import static io.grpc.stub.ClientCalls.asyncUnaryCall;
import static io.grpc.stub.ClientCalls.blockingServerStreamingCall;
import static io.grpc.stub.ClientCalls.blockingUnaryCall;
import static io.grpc.stub.ClientCalls.futureUnaryCall;
import static io.grpc.stub.ServerCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ServerCalls.asyncClientStreamingCall;
import static io.grpc.stub.ServerCalls.asyncServerStreamingCall;
import static io.grpc.stub.ServerCalls.asyncUnaryCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.30.0)",
    comments = "Source: rda.proto")
public final class RDAGrpc {

  private RDAGrpc() {}

  public static final String SERVICE_NAME = "RDA";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestHost,
      br.ufrn.lii.grpc.Rda.Servers> getListServersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "listServers",
      requestType = br.ufrn.lii.grpc.Rda.RequestHost.class,
      responseType = br.ufrn.lii.grpc.Rda.Servers.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestHost,
      br.ufrn.lii.grpc.Rda.Servers> getListServersMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestHost, br.ufrn.lii.grpc.Rda.Servers> getListServersMethod;
    if ((getListServersMethod = RDAGrpc.getListServersMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getListServersMethod = RDAGrpc.getListServersMethod) == null) {
          RDAGrpc.getListServersMethod = getListServersMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestHost, br.ufrn.lii.grpc.Rda.Servers>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "listServers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestHost.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.Servers.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("listServers"))
              .build();
        }
      }
    }
    return getListServersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestServer,
      br.ufrn.lii.grpc.Rda.Connection> getConnectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "connect",
      requestType = br.ufrn.lii.grpc.Rda.RequestServer.class,
      responseType = br.ufrn.lii.grpc.Rda.Connection.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestServer,
      br.ufrn.lii.grpc.Rda.Connection> getConnectMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestServer, br.ufrn.lii.grpc.Rda.Connection> getConnectMethod;
    if ((getConnectMethod = RDAGrpc.getConnectMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getConnectMethod = RDAGrpc.getConnectMethod) == null) {
          RDAGrpc.getConnectMethod = getConnectMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestServer, br.ufrn.lii.grpc.Rda.Connection>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "connect"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestServer.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.Connection.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("connect"))
              .build();
        }
      }
    }
    return getConnectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestConnection,
      br.ufrn.lii.grpc.Rda.Bool> getIsConnectedMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "isConnected",
      requestType = br.ufrn.lii.grpc.Rda.RequestConnection.class,
      responseType = br.ufrn.lii.grpc.Rda.Bool.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestConnection,
      br.ufrn.lii.grpc.Rda.Bool> getIsConnectedMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestConnection, br.ufrn.lii.grpc.Rda.Bool> getIsConnectedMethod;
    if ((getIsConnectedMethod = RDAGrpc.getIsConnectedMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getIsConnectedMethod = RDAGrpc.getIsConnectedMethod) == null) {
          RDAGrpc.getIsConnectedMethod = getIsConnectedMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestConnection, br.ufrn.lii.grpc.Rda.Bool>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "isConnected"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestConnection.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.Bool.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("isConnected"))
              .build();
        }
      }
    }
    return getIsConnectedMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestNode,
      br.ufrn.lii.grpc.Rda.Nodes> getBrowseNodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "browseNode",
      requestType = br.ufrn.lii.grpc.Rda.RequestNode.class,
      responseType = br.ufrn.lii.grpc.Rda.Nodes.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestNode,
      br.ufrn.lii.grpc.Rda.Nodes> getBrowseNodeMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestNode, br.ufrn.lii.grpc.Rda.Nodes> getBrowseNodeMethod;
    if ((getBrowseNodeMethod = RDAGrpc.getBrowseNodeMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getBrowseNodeMethod = RDAGrpc.getBrowseNodeMethod) == null) {
          RDAGrpc.getBrowseNodeMethod = getBrowseNodeMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestNode, br.ufrn.lii.grpc.Rda.Nodes>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "browseNode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestNode.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.Nodes.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("browseNode"))
              .build();
        }
      }
    }
    return getBrowseNodeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroup,
      br.ufrn.lii.grpc.Rda.Group> getCreateGroupMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "createGroup",
      requestType = br.ufrn.lii.grpc.Rda.RequestGroup.class,
      responseType = br.ufrn.lii.grpc.Rda.Group.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroup,
      br.ufrn.lii.grpc.Rda.Group> getCreateGroupMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroup, br.ufrn.lii.grpc.Rda.Group> getCreateGroupMethod;
    if ((getCreateGroupMethod = RDAGrpc.getCreateGroupMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getCreateGroupMethod = RDAGrpc.getCreateGroupMethod) == null) {
          RDAGrpc.getCreateGroupMethod = getCreateGroupMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestGroup, br.ufrn.lii.grpc.Rda.Group>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "createGroup"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestGroup.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.Group.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("createGroup"))
              .build();
        }
      }
    }
    return getCreateGroupMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroupName,
      br.ufrn.lii.grpc.Rda.Bool> getExistsGroupMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "existsGroup",
      requestType = br.ufrn.lii.grpc.Rda.RequestGroupName.class,
      responseType = br.ufrn.lii.grpc.Rda.Bool.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroupName,
      br.ufrn.lii.grpc.Rda.Bool> getExistsGroupMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroupName, br.ufrn.lii.grpc.Rda.Bool> getExistsGroupMethod;
    if ((getExistsGroupMethod = RDAGrpc.getExistsGroupMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getExistsGroupMethod = RDAGrpc.getExistsGroupMethod) == null) {
          RDAGrpc.getExistsGroupMethod = getExistsGroupMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestGroupName, br.ufrn.lii.grpc.Rda.Bool>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "existsGroup"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestGroupName.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.Bool.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("existsGroup"))
              .build();
        }
      }
    }
    return getExistsGroupMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroupName,
      br.ufrn.lii.grpc.Rda.SingleValue> getStartStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "startStream",
      requestType = br.ufrn.lii.grpc.Rda.RequestGroupName.class,
      responseType = br.ufrn.lii.grpc.Rda.SingleValue.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroupName,
      br.ufrn.lii.grpc.Rda.SingleValue> getStartStreamMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroupName, br.ufrn.lii.grpc.Rda.SingleValue> getStartStreamMethod;
    if ((getStartStreamMethod = RDAGrpc.getStartStreamMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getStartStreamMethod = RDAGrpc.getStartStreamMethod) == null) {
          RDAGrpc.getStartStreamMethod = getStartStreamMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestGroupName, br.ufrn.lii.grpc.Rda.SingleValue>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "startStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestGroupName.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.SingleValue.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("startStream"))
              .build();
        }
      }
    }
    return getStartStreamMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroupName,
      br.ufrn.lii.grpc.Rda.Bool> getRemoveGroupMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "removeGroup",
      requestType = br.ufrn.lii.grpc.Rda.RequestGroupName.class,
      responseType = br.ufrn.lii.grpc.Rda.Bool.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroupName,
      br.ufrn.lii.grpc.Rda.Bool> getRemoveGroupMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroupName, br.ufrn.lii.grpc.Rda.Bool> getRemoveGroupMethod;
    if ((getRemoveGroupMethod = RDAGrpc.getRemoveGroupMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getRemoveGroupMethod = RDAGrpc.getRemoveGroupMethod) == null) {
          RDAGrpc.getRemoveGroupMethod = getRemoveGroupMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestGroupName, br.ufrn.lii.grpc.Rda.Bool>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "removeGroup"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestGroupName.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.Bool.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("removeGroup"))
              .build();
        }
      }
    }
    return getRemoveGroupMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestItem,
      br.ufrn.lii.grpc.Rda.ItemResponse> getAddItemsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "addItems",
      requestType = br.ufrn.lii.grpc.Rda.RequestItem.class,
      responseType = br.ufrn.lii.grpc.Rda.ItemResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestItem,
      br.ufrn.lii.grpc.Rda.ItemResponse> getAddItemsMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestItem, br.ufrn.lii.grpc.Rda.ItemResponse> getAddItemsMethod;
    if ((getAddItemsMethod = RDAGrpc.getAddItemsMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getAddItemsMethod = RDAGrpc.getAddItemsMethod) == null) {
          RDAGrpc.getAddItemsMethod = getAddItemsMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestItem, br.ufrn.lii.grpc.Rda.ItemResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "addItems"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestItem.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.ItemResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("addItems"))
              .build();
        }
      }
    }
    return getAddItemsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestItem,
      br.ufrn.lii.grpc.Rda.ItemResponse> getRemoveItemsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "removeItems",
      requestType = br.ufrn.lii.grpc.Rda.RequestItem.class,
      responseType = br.ufrn.lii.grpc.Rda.ItemResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestItem,
      br.ufrn.lii.grpc.Rda.ItemResponse> getRemoveItemsMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestItem, br.ufrn.lii.grpc.Rda.ItemResponse> getRemoveItemsMethod;
    if ((getRemoveItemsMethod = RDAGrpc.getRemoveItemsMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getRemoveItemsMethod = RDAGrpc.getRemoveItemsMethod) == null) {
          RDAGrpc.getRemoveItemsMethod = getRemoveItemsMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestItem, br.ufrn.lii.grpc.Rda.ItemResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "removeItems"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestItem.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.ItemResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("removeItems"))
              .build();
        }
      }
    }
    return getRemoveItemsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestItemId,
      br.ufrn.lii.grpc.Rda.SingleValue> getReadCurrentValueMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "readCurrentValue",
      requestType = br.ufrn.lii.grpc.Rda.RequestItemId.class,
      responseType = br.ufrn.lii.grpc.Rda.SingleValue.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestItemId,
      br.ufrn.lii.grpc.Rda.SingleValue> getReadCurrentValueMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestItemId, br.ufrn.lii.grpc.Rda.SingleValue> getReadCurrentValueMethod;
    if ((getReadCurrentValueMethod = RDAGrpc.getReadCurrentValueMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getReadCurrentValueMethod = RDAGrpc.getReadCurrentValueMethod) == null) {
          RDAGrpc.getReadCurrentValueMethod = getReadCurrentValueMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestItemId, br.ufrn.lii.grpc.Rda.SingleValue>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "readCurrentValue"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestItemId.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.SingleValue.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("readCurrentValue"))
              .build();
        }
      }
    }
    return getReadCurrentValueMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroupName,
      br.ufrn.lii.grpc.Rda.Values> getReadCurrentValuesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "readCurrentValues",
      requestType = br.ufrn.lii.grpc.Rda.RequestGroupName.class,
      responseType = br.ufrn.lii.grpc.Rda.Values.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroupName,
      br.ufrn.lii.grpc.Rda.Values> getReadCurrentValuesMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestGroupName, br.ufrn.lii.grpc.Rda.Values> getReadCurrentValuesMethod;
    if ((getReadCurrentValuesMethod = RDAGrpc.getReadCurrentValuesMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getReadCurrentValuesMethod = RDAGrpc.getReadCurrentValuesMethod) == null) {
          RDAGrpc.getReadCurrentValuesMethod = getReadCurrentValuesMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestGroupName, br.ufrn.lii.grpc.Rda.Values>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "readCurrentValues"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestGroupName.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.Values.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("readCurrentValues"))
              .build();
        }
      }
    }
    return getReadCurrentValuesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestWrite,
      br.ufrn.lii.grpc.Rda.Bools> getWriteValuesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "writeValues",
      requestType = br.ufrn.lii.grpc.Rda.RequestWrite.class,
      responseType = br.ufrn.lii.grpc.Rda.Bools.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestWrite,
      br.ufrn.lii.grpc.Rda.Bools> getWriteValuesMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestWrite, br.ufrn.lii.grpc.Rda.Bools> getWriteValuesMethod;
    if ((getWriteValuesMethod = RDAGrpc.getWriteValuesMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getWriteValuesMethod = RDAGrpc.getWriteValuesMethod) == null) {
          RDAGrpc.getWriteValuesMethod = getWriteValuesMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestWrite, br.ufrn.lii.grpc.Rda.Bools>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "writeValues"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestWrite.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.Bools.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("writeValues"))
              .build();
        }
      }
    }
    return getWriteValuesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestItemId,
      br.ufrn.lii.grpc.Rda.ItemProperties> getGetItemPropertiesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getItemProperties",
      requestType = br.ufrn.lii.grpc.Rda.RequestItemId.class,
      responseType = br.ufrn.lii.grpc.Rda.ItemProperties.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestItemId,
      br.ufrn.lii.grpc.Rda.ItemProperties> getGetItemPropertiesMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestItemId, br.ufrn.lii.grpc.Rda.ItemProperties> getGetItemPropertiesMethod;
    if ((getGetItemPropertiesMethod = RDAGrpc.getGetItemPropertiesMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getGetItemPropertiesMethod = RDAGrpc.getGetItemPropertiesMethod) == null) {
          RDAGrpc.getGetItemPropertiesMethod = getGetItemPropertiesMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestItemId, br.ufrn.lii.grpc.Rda.ItemProperties>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "getItemProperties"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestItemId.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.ItemProperties.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("getItemProperties"))
              .build();
        }
      }
    }
    return getGetItemPropertiesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestConnection,
      br.ufrn.lii.grpc.Rda.Bool> getDisconnectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "disconnect",
      requestType = br.ufrn.lii.grpc.Rda.RequestConnection.class,
      responseType = br.ufrn.lii.grpc.Rda.Bool.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestConnection,
      br.ufrn.lii.grpc.Rda.Bool> getDisconnectMethod() {
    io.grpc.MethodDescriptor<br.ufrn.lii.grpc.Rda.RequestConnection, br.ufrn.lii.grpc.Rda.Bool> getDisconnectMethod;
    if ((getDisconnectMethod = RDAGrpc.getDisconnectMethod) == null) {
      synchronized (RDAGrpc.class) {
        if ((getDisconnectMethod = RDAGrpc.getDisconnectMethod) == null) {
          RDAGrpc.getDisconnectMethod = getDisconnectMethod =
              io.grpc.MethodDescriptor.<br.ufrn.lii.grpc.Rda.RequestConnection, br.ufrn.lii.grpc.Rda.Bool>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "disconnect"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.RequestConnection.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.ufrn.lii.grpc.Rda.Bool.getDefaultInstance()))
              .setSchemaDescriptor(new RDAMethodDescriptorSupplier("disconnect"))
              .build();
        }
      }
    }
    return getDisconnectMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RDAStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RDAStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RDAStub>() {
        @java.lang.Override
        public RDAStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RDAStub(channel, callOptions);
        }
      };
    return RDAStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RDABlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RDABlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RDABlockingStub>() {
        @java.lang.Override
        public RDABlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RDABlockingStub(channel, callOptions);
        }
      };
    return RDABlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RDAFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RDAFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RDAFutureStub>() {
        @java.lang.Override
        public RDAFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RDAFutureStub(channel, callOptions);
        }
      };
    return RDAFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class RDAImplBase implements io.grpc.BindableService {

    /**
     */
    public void listServers(br.ufrn.lii.grpc.Rda.RequestHost request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Servers> responseObserver) {
      asyncUnimplementedUnaryCall(getListServersMethod(), responseObserver);
    }

    /**
     */
    public void connect(br.ufrn.lii.grpc.Rda.RequestServer request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Connection> responseObserver) {
      asyncUnimplementedUnaryCall(getConnectMethod(), responseObserver);
    }

    /**
     */
    public void isConnected(br.ufrn.lii.grpc.Rda.RequestConnection request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bool> responseObserver) {
      asyncUnimplementedUnaryCall(getIsConnectedMethod(), responseObserver);
    }

    /**
     */
    public void browseNode(br.ufrn.lii.grpc.Rda.RequestNode request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Nodes> responseObserver) {
      asyncUnimplementedUnaryCall(getBrowseNodeMethod(), responseObserver);
    }

    /**
     */
    public void createGroup(br.ufrn.lii.grpc.Rda.RequestGroup request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Group> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateGroupMethod(), responseObserver);
    }

    /**
     * <pre>
     * não tem na interface do collector
     * </pre>
     */
    public void existsGroup(br.ufrn.lii.grpc.Rda.RequestGroupName request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bool> responseObserver) {
      asyncUnimplementedUnaryCall(getExistsGroupMethod(), responseObserver);
    }

    /**
     * <pre>
     * não tem na interface do collector
     * </pre>
     */
    public void startStream(br.ufrn.lii.grpc.Rda.RequestGroupName request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.SingleValue> responseObserver) {
      asyncUnimplementedUnaryCall(getStartStreamMethod(), responseObserver);
    }

    /**
     */
    public void removeGroup(br.ufrn.lii.grpc.Rda.RequestGroupName request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bool> responseObserver) {
      asyncUnimplementedUnaryCall(getRemoveGroupMethod(), responseObserver);
    }

    /**
     */
    public void addItems(br.ufrn.lii.grpc.Rda.RequestItem request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.ItemResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getAddItemsMethod(), responseObserver);
    }

    /**
     */
    public void removeItems(br.ufrn.lii.grpc.Rda.RequestItem request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.ItemResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getRemoveItemsMethod(), responseObserver);
    }

    /**
     */
    public void readCurrentValue(br.ufrn.lii.grpc.Rda.RequestItemId request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.SingleValue> responseObserver) {
      asyncUnimplementedUnaryCall(getReadCurrentValueMethod(), responseObserver);
    }

    /**
     */
    public void readCurrentValues(br.ufrn.lii.grpc.Rda.RequestGroupName request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Values> responseObserver) {
      asyncUnimplementedUnaryCall(getReadCurrentValuesMethod(), responseObserver);
    }

    /**
     */
    public void writeValues(br.ufrn.lii.grpc.Rda.RequestWrite request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bools> responseObserver) {
      asyncUnimplementedUnaryCall(getWriteValuesMethod(), responseObserver);
    }

    /**
     */
    public void getItemProperties(br.ufrn.lii.grpc.Rda.RequestItemId request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.ItemProperties> responseObserver) {
      asyncUnimplementedUnaryCall(getGetItemPropertiesMethod(), responseObserver);
    }

    /**
     */
    public void disconnect(br.ufrn.lii.grpc.Rda.RequestConnection request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bool> responseObserver) {
      asyncUnimplementedUnaryCall(getDisconnectMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListServersMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestHost,
                br.ufrn.lii.grpc.Rda.Servers>(
                  this, METHODID_LIST_SERVERS)))
          .addMethod(
            getConnectMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestServer,
                br.ufrn.lii.grpc.Rda.Connection>(
                  this, METHODID_CONNECT)))
          .addMethod(
            getIsConnectedMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestConnection,
                br.ufrn.lii.grpc.Rda.Bool>(
                  this, METHODID_IS_CONNECTED)))
          .addMethod(
            getBrowseNodeMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestNode,
                br.ufrn.lii.grpc.Rda.Nodes>(
                  this, METHODID_BROWSE_NODE)))
          .addMethod(
            getCreateGroupMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestGroup,
                br.ufrn.lii.grpc.Rda.Group>(
                  this, METHODID_CREATE_GROUP)))
          .addMethod(
            getExistsGroupMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestGroupName,
                br.ufrn.lii.grpc.Rda.Bool>(
                  this, METHODID_EXISTS_GROUP)))
          .addMethod(
            getStartStreamMethod(),
            asyncServerStreamingCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestGroupName,
                br.ufrn.lii.grpc.Rda.SingleValue>(
                  this, METHODID_START_STREAM)))
          .addMethod(
            getRemoveGroupMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestGroupName,
                br.ufrn.lii.grpc.Rda.Bool>(
                  this, METHODID_REMOVE_GROUP)))
          .addMethod(
            getAddItemsMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestItem,
                br.ufrn.lii.grpc.Rda.ItemResponse>(
                  this, METHODID_ADD_ITEMS)))
          .addMethod(
            getRemoveItemsMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestItem,
                br.ufrn.lii.grpc.Rda.ItemResponse>(
                  this, METHODID_REMOVE_ITEMS)))
          .addMethod(
            getReadCurrentValueMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestItemId,
                br.ufrn.lii.grpc.Rda.SingleValue>(
                  this, METHODID_READ_CURRENT_VALUE)))
          .addMethod(
            getReadCurrentValuesMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestGroupName,
                br.ufrn.lii.grpc.Rda.Values>(
                  this, METHODID_READ_CURRENT_VALUES)))
          .addMethod(
            getWriteValuesMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestWrite,
                br.ufrn.lii.grpc.Rda.Bools>(
                  this, METHODID_WRITE_VALUES)))
          .addMethod(
            getGetItemPropertiesMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestItemId,
                br.ufrn.lii.grpc.Rda.ItemProperties>(
                  this, METHODID_GET_ITEM_PROPERTIES)))
          .addMethod(
            getDisconnectMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                br.ufrn.lii.grpc.Rda.RequestConnection,
                br.ufrn.lii.grpc.Rda.Bool>(
                  this, METHODID_DISCONNECT)))
          .build();
    }
  }

  /**
   */
  public static final class RDAStub extends io.grpc.stub.AbstractAsyncStub<RDAStub> {
    private RDAStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RDAStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RDAStub(channel, callOptions);
    }

    /**
     */
    public void listServers(br.ufrn.lii.grpc.Rda.RequestHost request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Servers> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getListServersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void connect(br.ufrn.lii.grpc.Rda.RequestServer request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Connection> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getConnectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void isConnected(br.ufrn.lii.grpc.Rda.RequestConnection request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bool> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getIsConnectedMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void browseNode(br.ufrn.lii.grpc.Rda.RequestNode request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Nodes> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getBrowseNodeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createGroup(br.ufrn.lii.grpc.Rda.RequestGroup request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Group> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateGroupMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * não tem na interface do collector
     * </pre>
     */
    public void existsGroup(br.ufrn.lii.grpc.Rda.RequestGroupName request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bool> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getExistsGroupMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * não tem na interface do collector
     * </pre>
     */
    public void startStream(br.ufrn.lii.grpc.Rda.RequestGroupName request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.SingleValue> responseObserver) {
      asyncServerStreamingCall(
          getChannel().newCall(getStartStreamMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void removeGroup(br.ufrn.lii.grpc.Rda.RequestGroupName request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bool> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getRemoveGroupMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void addItems(br.ufrn.lii.grpc.Rda.RequestItem request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.ItemResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getAddItemsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void removeItems(br.ufrn.lii.grpc.Rda.RequestItem request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.ItemResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getRemoveItemsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void readCurrentValue(br.ufrn.lii.grpc.Rda.RequestItemId request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.SingleValue> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getReadCurrentValueMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void readCurrentValues(br.ufrn.lii.grpc.Rda.RequestGroupName request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Values> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getReadCurrentValuesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void writeValues(br.ufrn.lii.grpc.Rda.RequestWrite request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bools> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getWriteValuesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getItemProperties(br.ufrn.lii.grpc.Rda.RequestItemId request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.ItemProperties> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetItemPropertiesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void disconnect(br.ufrn.lii.grpc.Rda.RequestConnection request,
        io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bool> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getDisconnectMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class RDABlockingStub extends io.grpc.stub.AbstractBlockingStub<RDABlockingStub> {
    private RDABlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RDABlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RDABlockingStub(channel, callOptions);
    }

    /**
     */
    public br.ufrn.lii.grpc.Rda.Servers listServers(br.ufrn.lii.grpc.Rda.RequestHost request) {
      return blockingUnaryCall(
          getChannel(), getListServersMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.ufrn.lii.grpc.Rda.Connection connect(br.ufrn.lii.grpc.Rda.RequestServer request) {
      return blockingUnaryCall(
          getChannel(), getConnectMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.ufrn.lii.grpc.Rda.Bool isConnected(br.ufrn.lii.grpc.Rda.RequestConnection request) {
      return blockingUnaryCall(
          getChannel(), getIsConnectedMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.ufrn.lii.grpc.Rda.Nodes browseNode(br.ufrn.lii.grpc.Rda.RequestNode request) {
      return blockingUnaryCall(
          getChannel(), getBrowseNodeMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.ufrn.lii.grpc.Rda.Group createGroup(br.ufrn.lii.grpc.Rda.RequestGroup request) {
      return blockingUnaryCall(
          getChannel(), getCreateGroupMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * não tem na interface do collector
     * </pre>
     */
    public br.ufrn.lii.grpc.Rda.Bool existsGroup(br.ufrn.lii.grpc.Rda.RequestGroupName request) {
      return blockingUnaryCall(
          getChannel(), getExistsGroupMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * não tem na interface do collector
     * </pre>
     */
    public java.util.Iterator<br.ufrn.lii.grpc.Rda.SingleValue> startStream(
        br.ufrn.lii.grpc.Rda.RequestGroupName request) {
      return blockingServerStreamingCall(
          getChannel(), getStartStreamMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.ufrn.lii.grpc.Rda.Bool removeGroup(br.ufrn.lii.grpc.Rda.RequestGroupName request) {
      return blockingUnaryCall(
          getChannel(), getRemoveGroupMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.ufrn.lii.grpc.Rda.ItemResponse addItems(br.ufrn.lii.grpc.Rda.RequestItem request) {
      return blockingUnaryCall(
          getChannel(), getAddItemsMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.ufrn.lii.grpc.Rda.ItemResponse removeItems(br.ufrn.lii.grpc.Rda.RequestItem request) {
      return blockingUnaryCall(
          getChannel(), getRemoveItemsMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.ufrn.lii.grpc.Rda.SingleValue readCurrentValue(br.ufrn.lii.grpc.Rda.RequestItemId request) {
      return blockingUnaryCall(
          getChannel(), getReadCurrentValueMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.ufrn.lii.grpc.Rda.Values readCurrentValues(br.ufrn.lii.grpc.Rda.RequestGroupName request) {
      return blockingUnaryCall(
          getChannel(), getReadCurrentValuesMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.ufrn.lii.grpc.Rda.Bools writeValues(br.ufrn.lii.grpc.Rda.RequestWrite request) {
      return blockingUnaryCall(
          getChannel(), getWriteValuesMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.ufrn.lii.grpc.Rda.ItemProperties getItemProperties(br.ufrn.lii.grpc.Rda.RequestItemId request) {
      return blockingUnaryCall(
          getChannel(), getGetItemPropertiesMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.ufrn.lii.grpc.Rda.Bool disconnect(br.ufrn.lii.grpc.Rda.RequestConnection request) {
      return blockingUnaryCall(
          getChannel(), getDisconnectMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class RDAFutureStub extends io.grpc.stub.AbstractFutureStub<RDAFutureStub> {
    private RDAFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RDAFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RDAFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.ufrn.lii.grpc.Rda.Servers> listServers(
        br.ufrn.lii.grpc.Rda.RequestHost request) {
      return futureUnaryCall(
          getChannel().newCall(getListServersMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.ufrn.lii.grpc.Rda.Connection> connect(
        br.ufrn.lii.grpc.Rda.RequestServer request) {
      return futureUnaryCall(
          getChannel().newCall(getConnectMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.ufrn.lii.grpc.Rda.Bool> isConnected(
        br.ufrn.lii.grpc.Rda.RequestConnection request) {
      return futureUnaryCall(
          getChannel().newCall(getIsConnectedMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.ufrn.lii.grpc.Rda.Nodes> browseNode(
        br.ufrn.lii.grpc.Rda.RequestNode request) {
      return futureUnaryCall(
          getChannel().newCall(getBrowseNodeMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.ufrn.lii.grpc.Rda.Group> createGroup(
        br.ufrn.lii.grpc.Rda.RequestGroup request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateGroupMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * não tem na interface do collector
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<br.ufrn.lii.grpc.Rda.Bool> existsGroup(
        br.ufrn.lii.grpc.Rda.RequestGroupName request) {
      return futureUnaryCall(
          getChannel().newCall(getExistsGroupMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.ufrn.lii.grpc.Rda.Bool> removeGroup(
        br.ufrn.lii.grpc.Rda.RequestGroupName request) {
      return futureUnaryCall(
          getChannel().newCall(getRemoveGroupMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.ufrn.lii.grpc.Rda.ItemResponse> addItems(
        br.ufrn.lii.grpc.Rda.RequestItem request) {
      return futureUnaryCall(
          getChannel().newCall(getAddItemsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.ufrn.lii.grpc.Rda.ItemResponse> removeItems(
        br.ufrn.lii.grpc.Rda.RequestItem request) {
      return futureUnaryCall(
          getChannel().newCall(getRemoveItemsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.ufrn.lii.grpc.Rda.SingleValue> readCurrentValue(
        br.ufrn.lii.grpc.Rda.RequestItemId request) {
      return futureUnaryCall(
          getChannel().newCall(getReadCurrentValueMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.ufrn.lii.grpc.Rda.Values> readCurrentValues(
        br.ufrn.lii.grpc.Rda.RequestGroupName request) {
      return futureUnaryCall(
          getChannel().newCall(getReadCurrentValuesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.ufrn.lii.grpc.Rda.Bools> writeValues(
        br.ufrn.lii.grpc.Rda.RequestWrite request) {
      return futureUnaryCall(
          getChannel().newCall(getWriteValuesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.ufrn.lii.grpc.Rda.ItemProperties> getItemProperties(
        br.ufrn.lii.grpc.Rda.RequestItemId request) {
      return futureUnaryCall(
          getChannel().newCall(getGetItemPropertiesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.ufrn.lii.grpc.Rda.Bool> disconnect(
        br.ufrn.lii.grpc.Rda.RequestConnection request) {
      return futureUnaryCall(
          getChannel().newCall(getDisconnectMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_SERVERS = 0;
  private static final int METHODID_CONNECT = 1;
  private static final int METHODID_IS_CONNECTED = 2;
  private static final int METHODID_BROWSE_NODE = 3;
  private static final int METHODID_CREATE_GROUP = 4;
  private static final int METHODID_EXISTS_GROUP = 5;
  private static final int METHODID_START_STREAM = 6;
  private static final int METHODID_REMOVE_GROUP = 7;
  private static final int METHODID_ADD_ITEMS = 8;
  private static final int METHODID_REMOVE_ITEMS = 9;
  private static final int METHODID_READ_CURRENT_VALUE = 10;
  private static final int METHODID_READ_CURRENT_VALUES = 11;
  private static final int METHODID_WRITE_VALUES = 12;
  private static final int METHODID_GET_ITEM_PROPERTIES = 13;
  private static final int METHODID_DISCONNECT = 14;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final RDAImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(RDAImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_SERVERS:
          serviceImpl.listServers((br.ufrn.lii.grpc.Rda.RequestHost) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Servers>) responseObserver);
          break;
        case METHODID_CONNECT:
          serviceImpl.connect((br.ufrn.lii.grpc.Rda.RequestServer) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Connection>) responseObserver);
          break;
        case METHODID_IS_CONNECTED:
          serviceImpl.isConnected((br.ufrn.lii.grpc.Rda.RequestConnection) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bool>) responseObserver);
          break;
        case METHODID_BROWSE_NODE:
          serviceImpl.browseNode((br.ufrn.lii.grpc.Rda.RequestNode) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Nodes>) responseObserver);
          break;
        case METHODID_CREATE_GROUP:
          serviceImpl.createGroup((br.ufrn.lii.grpc.Rda.RequestGroup) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Group>) responseObserver);
          break;
        case METHODID_EXISTS_GROUP:
          serviceImpl.existsGroup((br.ufrn.lii.grpc.Rda.RequestGroupName) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bool>) responseObserver);
          break;
        case METHODID_START_STREAM:
          serviceImpl.startStream((br.ufrn.lii.grpc.Rda.RequestGroupName) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.SingleValue>) responseObserver);
          break;
        case METHODID_REMOVE_GROUP:
          serviceImpl.removeGroup((br.ufrn.lii.grpc.Rda.RequestGroupName) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bool>) responseObserver);
          break;
        case METHODID_ADD_ITEMS:
          serviceImpl.addItems((br.ufrn.lii.grpc.Rda.RequestItem) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.ItemResponse>) responseObserver);
          break;
        case METHODID_REMOVE_ITEMS:
          serviceImpl.removeItems((br.ufrn.lii.grpc.Rda.RequestItem) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.ItemResponse>) responseObserver);
          break;
        case METHODID_READ_CURRENT_VALUE:
          serviceImpl.readCurrentValue((br.ufrn.lii.grpc.Rda.RequestItemId) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.SingleValue>) responseObserver);
          break;
        case METHODID_READ_CURRENT_VALUES:
          serviceImpl.readCurrentValues((br.ufrn.lii.grpc.Rda.RequestGroupName) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Values>) responseObserver);
          break;
        case METHODID_WRITE_VALUES:
          serviceImpl.writeValues((br.ufrn.lii.grpc.Rda.RequestWrite) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bools>) responseObserver);
          break;
        case METHODID_GET_ITEM_PROPERTIES:
          serviceImpl.getItemProperties((br.ufrn.lii.grpc.Rda.RequestItemId) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.ItemProperties>) responseObserver);
          break;
        case METHODID_DISCONNECT:
          serviceImpl.disconnect((br.ufrn.lii.grpc.Rda.RequestConnection) request,
              (io.grpc.stub.StreamObserver<br.ufrn.lii.grpc.Rda.Bool>) responseObserver);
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

  private static abstract class RDABaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RDABaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return br.ufrn.lii.grpc.Rda.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RDA");
    }
  }

  private static final class RDAFileDescriptorSupplier
      extends RDABaseDescriptorSupplier {
    RDAFileDescriptorSupplier() {}
  }

  private static final class RDAMethodDescriptorSupplier
      extends RDABaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RDAMethodDescriptorSupplier(String methodName) {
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
      synchronized (RDAGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RDAFileDescriptorSupplier())
              .addMethod(getListServersMethod())
              .addMethod(getConnectMethod())
              .addMethod(getIsConnectedMethod())
              .addMethod(getBrowseNodeMethod())
              .addMethod(getCreateGroupMethod())
              .addMethod(getExistsGroupMethod())
              .addMethod(getStartStreamMethod())
              .addMethod(getRemoveGroupMethod())
              .addMethod(getAddItemsMethod())
              .addMethod(getRemoveItemsMethod())
              .addMethod(getReadCurrentValueMethod())
              .addMethod(getReadCurrentValuesMethod())
              .addMethod(getWriteValuesMethod())
              .addMethod(getGetItemPropertiesMethod())
              .addMethod(getDisconnectMethod())
              .build();
        }
      }
    }
    return result;
  }
}
