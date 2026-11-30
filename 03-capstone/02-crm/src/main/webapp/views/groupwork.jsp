<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<!--  -->
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:set var="pageTitle" value="Danh sách dự án" scope="request" />
<c:set var="useDataTable" value="true" scope="request" />

<div class="container-fluid">
  <div class="row bg-title">
    <div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
      <h4 class="page-title">Danh sách dự án</h4>
    </div>
    <div class="col-lg-9 col-sm-8 col-md-8 col-xs-12 text-right">
      <a
        href="${pageContext.request.contextPath}/groupworks/add"
        class="btn btn-sm btn-success"
        >Thêm mới</a
      >
    </div>
    <!-- /.col-lg-12 -->
  </div>
  <!-- /row -->
  <div class="row">
    <div class="col-sm-12">
      <div class="white-box">
        <div class="table-responsive">
          <table class="table" id="example">
            <thead>
              <tr>
                <th>STT</th>
                <th>Tên Dự Án</th>
                <th>Ngày Bắt Đầu</th>
                <th>Ngày Kết Thúc</th>
                <th>Trạng Thái</th>
                <th>Hành Động</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach items="${groupworks}" var="groupwork" varStatus="status">
                <tr>
                  <td>${status.count}</td>
                  <td><c:out value="${groupwork.projectName}" /></td>
                  <td>${groupwork.startDateText}</td>
                  <td>${groupwork.endDateText}</td>
                  <td><c:out value="${groupwork.statusName}" /></td>
                  <td>
                    <a
                      href="${pageContext.request.contextPath}/groupworks/${groupwork.id}/edit"
                      class="btn btn-sm btn-primary"
                      >Sửa</a
                    >
                    <form
                      style="display: inline"
                      action="${pageContext.request.contextPath}/groupworks/${groupwork.id}/delete"
                      method="post"
                      onsubmit="return confirm('Xóa dự án sẽ xóa luôn toàn bộ công việc thuộc dự án này. Bạn có chắc không?');"
                    >
                      <button type="submit" class="btn btn-sm btn-danger">
                        Xóa
                      </button>
                    </form>
                    <a
                      href="${pageContext.request.contextPath}/groupworks/${groupwork.id}/details"
                      class="btn btn-sm btn-info"
                      >Xem</a
                    >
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
