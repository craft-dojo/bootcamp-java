<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<!--  -->
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:set
  var="pageTitle"
  scope="request"
  value="${form.edit ? 'Cập nhật thông tin' : 'Thêm mới người dùng'}"
/>

<c:choose>
  <c:when test="${form.edit}">
    <c:url var="formAction" value="/users/${form.id}/edit" />
  </c:when>
  <c:otherwise>
    <c:url var="formAction" value="/users/add" />
  </c:otherwise>
</c:choose>

<div class="container-fluid">
  <!-- .row -->
  <div class="row bg-title">
    <div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
      <h4 class="page-title"><c:out value="${pageTitle}" /></h4>
    </div>
  </div>
  <!-- /.row -->

  <!-- .row -->
  <div class="row">
    <div class="col-md-2 col-12"></div>
    <div class="col-md-8 col-xs-12">
      <div class="white-box">
        <form
          class="form-horizontal form-material"
          action="${formAction}"
          method="post"
        >
          <div class="form-group ${not empty form.errors.firstName ? 'has-error' : ''}">
            <label class="col-md-12" for="firstName">First name</label>
            <div class="col-md-12">
              <input
                type="text"
                id="firstName"
                name="firstName"
                class="form-control form-control-line"
                value="<c:out value='${form.values.firstName}' />"
              />
              <c:if test="${not empty form.errors.firstName}">
                <span class="help-block"><c:out value="${form.errors.firstName}" /></span>
              </c:if>
            </div>
          </div>

          <div class="form-group ${not empty form.errors.lastName ? 'has-error' : ''}">
            <label class="col-md-12" for="lastName">Last name</label>
            <div class="col-md-12">
              <input
                type="text"
                id="lastName"
                name="lastName"
                class="form-control form-control-line"
                value="<c:out value='${form.values.lastName}' />"
              />
              <c:if test="${not empty form.errors.lastName}">
                <span class="help-block"><c:out value="${form.errors.lastName}" /></span>
              </c:if>
            </div>
          </div>

          <div class="form-group ${not empty form.errors.email ? 'has-error' : ''}">
            <label class="col-md-12" for="email">Email</label>
            <div class="col-md-12">
              <input
                type="email"
                id="email"
                name="email"
                class="form-control form-control-line"
                value="<c:out value='${form.values.email}' />"
              />
              <c:if test="${not empty form.errors.email}">
                <span class="help-block"><c:out value="${form.errors.email}" /></span>
              </c:if>
            </div>
          </div>

          <div class="form-group ${not empty form.errors.password ? 'has-error' : ''}">
            <label class="col-md-12" for="password">Password</label>
            <div class="col-md-12">
              <input
                type="password"
                id="password"
                name="password"
                autocomplete="new-password"
                placeholder="${form.edit ? 'Để trống nếu không đổi mật khẩu' : ''}"
                class="form-control form-control-line"
              />
              <c:if test="${not empty form.errors.password}">
                <span class="help-block"><c:out value="${form.errors.password}" /></span>
              </c:if>
            </div>
          </div>

          <div class="form-group ${not empty form.errors.phone ? 'has-error' : ''}">
            <label class="col-md-12" for="phone">Phone No</label>
            <div class="col-md-12">
              <input
                type="text"
                id="phone"
                name="phone"
                placeholder="123 456 7890"
                class="form-control form-control-line"
                value="<c:out value='${form.values.phone}' />"
              />
              <c:if test="${not empty form.errors.phone}">
                <span class="help-block"><c:out value="${form.errors.phone}" /></span>
              </c:if>
            </div>
          </div>

          <div class="form-group ${not empty form.errors.roleId ? 'has-error' : ''}">
            <label class="col-md-12" for="roleId">Role</label>
            <div class="col-md-12">
              <select id="roleId" name="roleId" class="form-control form-control-line">
                <option value="">-- Chọn quyền --</option>
                <c:forEach items="${roles}" var="role">
                  <option
                    value="${role.id}"
                    ${form.values.roleId eq role.id ? 'selected' : ''}
                  >
                    <c:out value="${role.name}" />
                  </option>
                </c:forEach>
              </select>
              <c:if test="${not empty form.errors.roleId}">
                <span class="help-block"><c:out value="${form.errors.roleId}" /></span>
              </c:if>
            </div>
          </div>

          <div class="form-group ${not empty form.errors.country ? 'has-error' : ''}">
            <label class="col-sm-12" for="country">Select Country</label>
            <div class="col-sm-12">
              <select id="country" name="country" class="form-control form-control-line">
                <c:forTokens items="London,India,Usa,Canada,Thailand" delims="," var="item">
                  <option
                    value="${item}"
                    ${form.values.country eq item ? 'selected' : ''}
                  >
                    ${item}
                  </option>
                </c:forTokens>
              </select>
              <c:if test="${not empty form.errors.country}">
                <span class="help-block"><c:out value="${form.errors.country}" /></span>
              </c:if>
            </div>
          </div>

          <div class="form-group">
            <div class="col-sm-12">
              <button type="submit" class="btn btn-success">
                ${form.edit ? 'Cập nhật' : 'Thêm mới'}
              </button>
              <a
                href="${pageContext.request.contextPath}/users"
                class="btn btn-primary"
              >
                Quay lại
              </a>
            </div>
          </div>
        </form>
      </div>
    </div>
    <div class="col-md-2 col-12"></div>
  </div>
  <!-- /.row -->
</div>
<!-- /.container-fluid -->
