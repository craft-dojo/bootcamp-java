<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<!--  -->
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:set var="pageTitle" value="Danh sách quyền" scope="request" />
<c:set var="useDataTable" value="true" scope="request" />

<div class="container-fluid">
  <!-- /row -->
  <div class="row bg-title">
    <div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
      <h4 class="page-title">Danh sách quyền</h4>
    </div>

    <div class="col-lg-9 col-sm-8 col-md-8 col-xs-12 text-right">
      <a
        href="${pageContext.request.contextPath}/roles/add"
        class="btn btn-sm btn-success"
        >Thêm mới</a
      >
    </div>
    <!-- /.col-lg-12 -->
  </div>
  <!-- /.row -->

  <!-- row -->
  <div class="row">
    <div class="col-sm-12">
      <div class="white-box">
        <div class="table-responsive">
          <table class="table" id="example">
            <thead>
              <tr>
                <th>ID</th>
                <th>Tên Quyền</th>
                <th>Mô Tả</th>
                <th>Ngày tạo</th>
                <th>Ngày cập nhật</th>
                <th>Hành Động</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach items="${roles}" var="role">
              <tr>
                <td>${role.id}</td>
                <td>${role.name}</td>
                <td>${role.description}</td>
                <td>${role.createdAt}</td>
                <td>${role.updatedAt}</td>
                <td>
                  <a
                    href="${pageContext.request.contextPath}/roles/${role.id}/edit"
                    class="btn btn-sm btn-primary"
                    >Sửa</a
                  >
                  <form
                    style="display: inline"
                    action="${pageContext.request.contextPath}/roles/${role.id}/delete"
                    method="post"
                    onsubmit="
                      return confirm('Are you sure? The action can\'t rollback!');"
                  >
                    <input type="hidden" name="id" value="${role.id}" />
                    <button type="submit" class="btn btn-sm btn-danger">
                      Xóa
                    </button>
                  </form>
                </td>
              </tr>
              </c:forEach>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>
  <!-- /.row -->
</div>
<!-- /.container-fluid -->
