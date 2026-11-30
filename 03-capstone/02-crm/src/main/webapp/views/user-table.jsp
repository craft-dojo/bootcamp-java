<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<!--  -->
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:set var="pageTitle" value="Danh sách thành viên" scope="request" />
<c:set var="useDataTable" value="true" scope="request" />

<div class="container-fluid">
  <!-- /row -->
  <div class="row bg-title">
    <div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
      <h4 class="page-title">Danh sách thành viên</h4>
    </div>
    <div class="col-lg-9 col-sm-8 col-md-8 col-xs-12 text-right">
      <a
        href="${pageContext.request.contextPath}/users/add"
        class="btn btn-sm btn-success"
      >
        Thêm mới
      </a>
    </div>
    <!-- /.col-lg-12 -->
  </div>
  <!-- /.row -->

  <!-- /row -->
  <div class="row">
    <div class="col-sm-12">
      <div class="white-box">
        <div class="table-responsive">
          <table class="table" id="example">
            <thead>
              <tr>
                <th>STT</th>
                <th>Email</th>
                <th>First Name</th>
                <th>Last Name</th>
                <th>Phone</th>
                <th>Country</th>
                <th>Role</th>
                <th>#</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach items="${users}" var="user">
                <tr>
                  <td><c:out value="${user.id}" /></td>
                  <td><c:out value="${user.email}" /></td>
                  <td><c:out value="${user.firstName}" /></td>
                  <td><c:out value="${user.lastName}" /></td>
                  <td><c:out value="${user.phone}" /></td>
                  <td><c:out value="${user.country}" /></td>
                  <td><c:out value="${user.roleName}" /></td>
                  <td>
                    <a
                      href="${pageContext.request.contextPath}/users/${user.id}/edit"
                      class="btn btn-sm btn-primary"
                    >
                      Sửa
                    </a>
                    <form
                      style="display: inline"
                      action="${pageContext.request.contextPath}/users/${user.id}/delete"
                      method="post"
                      onsubmit="
                        return confirm(
                          'Bạn có chắc muốn xóa người dùng này? Hành động không thể hoàn tác.',
                        );
                      "
                    >
                      <button type="submit" class="btn btn-sm btn-danger">
                        Xóa
                      </button>
                    </form>
                    <a
                      class="btn btn-sm btn-info"
                      href="${pageContext.request.contextPath}/users/${user.id}/details"
                    >
                      Xem
                    </a>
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
