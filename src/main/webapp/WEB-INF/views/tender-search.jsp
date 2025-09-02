<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>High Value Tender Search - IREPS</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        .header-section {
            background: linear-gradient(135deg, #1e3c72 0%, #2a5298 100%);
            color: white;
            padding: 20px 0;
        }
        .search-form {
            background: #f8f9fa;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 4px 6px rgba(0,0,0,0.1);
            margin: 20px 0;
        }
        .result-table {
            margin-top: 30px;
        }
        .tender-description {
            max-width: 300px;
            white-space: nowrap;
            overflow: hidden;
            text-overflow: ellipsis;
        }
        .form-label {
            font-weight: 600;
            color: #333;
        }
        .btn-search {
            background: linear-gradient(45deg, #28a745, #20c997);
            border: none;
            padding: 12px 30px;
            font-weight: 600;
        }
        .btn-search:hover {
            transform: translateY(-2px);
            box-shadow: 0 4px 8px rgba(0,0,0,0.2);
        }
    </style>
</head>
<body>
    <!-- Header -->
    <div class="header-section">
        <div class="container">
            <div class="row align-items-center">
                <div class="col-md-2">
                    <img src="assets/logo.png" alt="Logo" height="60">
                </div>
                <div class="col-md-8 text-center">
                    <h2>Government eMarketplace</h2>
                    <h4 class="text-warning">Indian Railways E-Procurement System</h4>
                </div>
                <div class="col-md-2 text-end">
                    <img src="assets/stqc.png" alt="STQC" height="50">
                </div>
            </div>
        </div>
    </div>

    <div class="container mt-4">
        <!-- Search Form -->
        <div class="search-form">
            <div class="row mb-3">
                <div class="col-12">
                    <h3 class="text-primary mb-3">
                        <i class="fas fa-search"></i> High Value Tenders (Above 100 Cr)
                    </h3>
                </div>
            </div>
            
            <form:form action="searchTenders" method="post" modelAttribute="searchCriteria" id="searchForm">
                <div class="row">
                    <!-- Organization -->
                    <div class="col-md-3 mb-3">
                        <label class="form-label">Organization <span class="text-danger">*</span></label>
                        <form:select path="organization" class="form-control" id="organization" onchange="loadZones()">
                            <form:option value="-1">Select Organization</form:option>
                            <c:forEach var="org" items="${organizations}">
                                <form:option value="${org.orgCode}">${org.orgName}</form:option>
                            </c:forEach>
                        </form:select>
                    </div>
                    
                    <!-- Zone -->
                    <div class="col-md-3 mb-3">
                        <label class="form-label">Zone</label>
                        <form:select path="zone" class="form-control" id="zone" onchange="loadDepartments()">
                            <form:option value="-1">All Zones</form:option>
                        </form:select>
                    </div>
                    
                    <!-- Department -->
                    <div class="col-md-3 mb-3">
                        <label class="form-label">Department</label>
                        <form:select path="department" class="form-control" id="department" onchange="loadUnits()">
                            <form:option value="-1">All Departments</form:option>
                        </form:select>
                    </div>
                    
                    <!-- Unit -->
                    <div class="col-md-3 mb-3">
                        <label class="form-label">Unit</label>
                        <form:select path="unit" class="form-control" id="unit">
                            <form:option value="-1">All Units</form:option>
                        </form:select>
                    </div>
                </div>
                
                <div class="row">
                    <!-- Work Area -->
                    <div class="col-md-4 mb-3">
                        <label class="form-label">Work Area</label>
                        <form:select path="workArea" class="form-control">
                            <form:option value="-1">All Work Areas</form:option>
                            <form:option value="PT">Supply</form:option>
                            <form:option value="WT">Works</form:option>
                            <form:option value="LT">Lease</form:option>
                        </form:select>
                    </div>
                    
                    <!-- Date Range -->
                    <div class="col-md-3 mb-3">
                        <label class="form-label">From Date</label>
                        <form:input path="fromDate" type="date" class="form-control" value="2010-01-01"/>
                    </div>
                    
                    <div class="col-md-3 mb-3">
                        <label class="form-label">To Date</label>
                        <form:input path="toDate" type="date" class="form-control" value="2025-01-01"/>
                    </div>
                    
                    <div class="col-md-2 mb-3 d-flex align-items-end">
                        <button type="submit" class="btn btn-primary btn-search w-100">
                            <i class="fas fa-search"></i> Search Tenders
                        </button>
                    </div>
                </div>
            </form:form>
        </div>

        <!-- Results Section -->
        <c:if test="${not empty tenderResults}">
            <div class="result-table">
                <div class="d-flex justify-content-between align-items-center mb-3">
                    <h4 class="text-success">Search Results</h4>
                    <span class="badge bg-primary fs-6">${resultCount} Tenders Found</span>
                </div>
                
                <div class="table-responsive">
                    <table class="table table-striped table-hover">
                        <thead class="table-dark">
                            <tr>
                                <th>S.No</th>
                                <th>Tender Number</th>
                                <th>Tender Description</th>
                                <th>Zone</th>
                                <th>Department</th>
                                <th>Work Area</th>
                                <th>Estimated Value (₹)</th>
                                <th>Opening Date</th>
                                <th>Bidding System</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="tender" items="${tenderResults}" varStatus="status">
                                <tr>
                                    <td>${status.index + 1}</td>
                                    <td><strong>${tender.tenderNumber}</strong></td>
                                    <td class="tender-description" title="${tender.tenderDescription}">
                                        ${tender.tenderDescription}
                                    </td>
                                    <td>${tender.zone}</td>
                                    <td>${tender.deptName}</td>
                                    <td>
                                        <span class="badge bg-info">${tender.workArea}</span>
                                    </td>
                                    <td class="text-end">
                                        <strong>₹ <c:out value="${tender.estimatedValue}" /></strong>
                                    </td>
                                    <td>${tender.tenderOpeningDate}</td>
                                    <td>${tender.biddingSystem}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </c:if>
        
        <c:if test="${empty tenderResults and not empty param.searched}">
            <div class="alert alert-warning text-center mt-4">
                <h5><i class="fas fa-exclamation-triangle"></i> No Results Found</h5>
                <p>No tenders match your search criteria. Try adjusting your filters.</p>
            </div>
        </c:if>
    </div>

    <!-- Footer -->
    <footer class="bg-dark text-white text-center py-3 mt-5">
        <div class="container">
            <img src="assets/footer-logo.png" alt="Footer Logo" height="30" class="me-3">
            <span>Developed by CRIS | © 2025 Indian Railways</span>
        </div>
    </footer>

    <script>
        function loadZones() {
            var orgCode = $('#organization').val();
            if (orgCode && orgCode !== '-1') {
                $.ajax({
                    type: "POST",
                    url: "getZones",
                    data: { organization: orgCode },
                    success: function(result) {
                        $('#zone').empty();
                        $('#zone').append('<option value="-1">All Zones</option>');
                        
                        if (result.trim()) {
                            var zones = result.split('^');
                            for (var i = 0; i < zones.length - 1; i += 2) {
                                $('#zone').append('<option value="' + zones[i+1] + '">' + zones[i] + '</option>');
                            }
                        }
                        
                        // Clear dependent dropdowns
                        $('#department').empty().append('<option value="-1">All Departments</option>');
                        $('#unit').empty().append('<option value="-1">All Units</option>');
                    },
                    error: function() {
                        alert('Error loading zones');
                    }
                });
            } else {
                $('#zone').empty().append('<option value="-1">All Zones</option>');
                $('#department').empty().append('<option value="-1">All Departments</option>');
                $('#unit').empty().append('<option value="-1">All Units</option>');
            }
        }
        
        function loadDepartments() {
            var orgCode = $('#organization').val();
            var zoneCode = $('#zone').val();
            
            if (orgCode && orgCode !== '-1' && zoneCode && zoneCode !== '-1') {
                $.ajax({
                    type: "POST",
                    url: "getDepartments",
                    data: { 
                        organization: orgCode,
                        zone: zoneCode
                    },
                    success: function(result) {
                        $('#department').empty();
                        $('#department').append('<option value="-1">All Departments</option>');
                        
                        if (result.trim()) {
                            var departments = result.split('^');
                            for (var i = 0; i < departments.length - 1; i += 2) {
                                $('#department').append('<option value="' + departments[i+1] + '">' + departments[i] + '</option>');
                            }
                        }
                        
                        // Clear unit dropdown
                        $('#unit').empty().append('<option value="-1">All Units</option>');
                    },
                    error: function() {
                        alert('Error loading departments');
                    }
                });
            } else {
                $('#department').empty().append('<option value="-1">All Departments</option>');
                $('#unit').empty().append('<option value="-1">All Units</option>');
            }
        }
        
        function loadUnits() {
            var zoneCode = $('#zone').val();
            var deptCode = $('#department').val();
            
            if (zoneCode && zoneCode !== '-1' && deptCode && deptCode !== '-1') {
                $.ajax({
                    type: "POST",
                    url: "getUnits",
                    data: { 
                        zone: zoneCode,
                        department: deptCode
                    },
                    success: function(result) {
                        $('#unit').empty();
                        $('#unit').append('<option value="-1">All Units</option>');
                        
                        if (result.trim()) {
                            var units = result.split('^');
                            for (var i = 0; i < units.length - 1; i += 2) {
                                $('#unit').append('<option value="' + units[i+1] + '">' + units[i] + '</option>');
                            }
                        }
                    },
                    error: function() {
                        alert('Error loading units');
                    }
                });
            } else {
                $('#unit').empty().append('<option value="-1">All Units</option>');
            }
        }

        // Form validation
        $('#searchForm').on('submit', function(e) {
            var orgCode = $('#organization').val();
            if (orgCode === '-1') {
                alert('Please select an Organization');
                e.preventDefault();
                return false;
            }
        });
    </script>
</body>
</html>