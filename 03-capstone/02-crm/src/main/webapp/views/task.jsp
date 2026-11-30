<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<!--  -->
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:set var="pageTitle" value="Danh sách công việc" scope="request" />
<c:set var="useDataTable" value="true" scope="request" />

<div class="container-fluid">
  <div class="row bg-title">
    <div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
      <h4 class="page-title">Danh sách công việc</h4>
    </div>
    <div class="col-lg-9 col-sm-8 col-md-8 col-xs-12 text-right">
      <a
        href="${pageContext.request.contextPath}/tasks/add"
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
                <th>Tên Công Việc</th>
                <th>Dự Án</th>
                <th>Người Thực Hiện</th>
                <th>Ngày Bắt Đầu</th>
                <th>Ngày Kết Thúc</th>
                <th>Trạng Thái</th>
                <th>Hành Động</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach items="${tasks}" var="task" varStatus="status">
                <tr>
                  <td>${status.count}</td>
                  <td><c:out value="${task.taskName}" /></td>
                  <td><c:out value="${task.projectName}" /></td>
                  <td>
                    <c:choose>
                      <c:when test="${empty task.userFullName}">Chưa giao</c:when>
                      <c:otherwise><c:out value="${task.userFullName}" /></c:otherwise>
                    </c:choose>
                  </td>
                  <td>${task.startDateText}</td>
                  <td>${task.endDateText}</td>
                  <td><c:out value="${task.statusName}" /></td>
                  <td>
                    <a
                      href="${pageContext.request.contextPath}/tasks/${task.id}/edit"
                      class="btn btn-sm btn-primary"
                      >Sửa</a
                    >
                    <form
                      style="display: inline"
                      action="${pageContext.request.contextPath}/tasks/${task.id}/delete"
                      method="post"
                      onsubmit="return confirm('Bạn có chắc muốn xóa công việc này? Hành động không thể hoàn tác.');"
                    >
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
