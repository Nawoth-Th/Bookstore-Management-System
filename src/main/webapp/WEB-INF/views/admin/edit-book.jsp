<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Book - Admin Dashboard - BOOKverse</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <div class="admin-container">
        <jsp:include page="admin-sidebar.jsp" />
        
        <div class="admin-content">
            <div class="admin-header">
                <h1 class="admin-title">Edit Book</h1>
                <div>
                    <span class="me-2">Welcome, ${sessionScope.user.fullName}</span>
                    <a href="${pageContext.request.contextPath}/profile" class="btn btn-sm btn-outline-primary">
                        <i class="bi bi-person"></i> Profile
                    </a>
                </div>
            </div>
            
            <div class="admin-card">
                <c:if test="${not empty error}">
                    <div class="alert alert-danger" role="alert">
                        ${error}
                    </div>
                </c:if>
                
                <form action="${pageContext.request.contextPath}/admin/books/update" method="post" enctype="multipart/form-data">
                    <input type="hidden" name="isbn" value="${book.isbn}">
                    
                    <div class="row">
                        <div class="col-md-6">
                            <div class="mb-3">
                                <label for="isbn" class="form-label">ISBN</label>
                                <input type="text" class="form-control" id="isbn" value="${book.isbn}" disabled>
                                <div class="form-text">ISBN cannot be changed.</div>
                            </div>

                            <div class="mb-3">
                                <label for="coverImage" class="form-label">Cover Image</label>
                                <input type="file" class="form-control" id="coverImage" name="coverImage" accept="image/*">
                                <div class="form-text">Upload a new cover image or leave blank to keep the current one.</div>
                            </div>

                            <div class="mb-3">
                                <div id="imagePreview" class="mt-2">
                                    <img id="preview" src="${pageContext.request.contextPath}${book.coverImage}" alt="Cover Preview" style="max-width: 200px; max-height: 300px;" class="img-thumbnail">
                                </div>
                            </div>
                            
                            <div class="mb-3">
                                <label for="title" class="form-label">Title</label>
                                <input type="text" class="form-control" id="title" name="title" value="${book.title}" required>
                            </div>
                            
                            <div class="mb-3">
                                <label for="author" class="form-label">Author</label>
                                <input type="text" class="form-control" id="author" name="author" value="${book.author}" required>
                            </div>
                            
                            <div class="mb-3">
                                <label for="price" class="form-label">Price</label>
                                <input type="number" class="form-control" id="price" name="price" step="0.01" min="0" value="${book.price}" required>
                            </div>
                        </div>
                        
                        <div class="col-md-6">
                            <div class="mb-3">
                                <label for="rating" class="form-label">Rating</label>
                                <input type="number" class="form-control" id="rating" name="rating" step="0.1" min="0" max="5" value="${book.rating}" required>
                            </div>
                            
                            <div class="mb-3">
                                <label for="quantity" class="form-label">Quantity</label>
                                <input type="number" class="form-control" id="quantity" name="quantity" min="0" value="${book.quantity}" required>
                            </div>
                            
                            <div class="mb-3">
                                <label for="category" class="form-label">Category</label>
                                <select class="form-control" id="category" name="category" required>
                                    <option value="">Select Category</option>
                                    <option value="Programming" ${book.category eq 'Programming' ? 'selected' : ''}>Programming</option>
                                    <option value="Science" ${book.category eq 'Science' ? 'selected' : ''}>Science</option>
                                    <option value="Fiction" ${book.category eq 'Fiction' ? 'selected' : ''}>Fiction</option>
                                    <option value="Business" ${book.category eq 'Business' ? 'selected' : ''}>Business</option>
                                    <option value="Biography" ${book.category eq 'Biography' ? 'selected' : ''}>Biography</option>
                                    <option value="Philosophy" ${book.category eq 'Philosophy' ? 'selected' : ''}>Philosophy</option>
                                    <option value="Psychology" ${book.category eq 'Psychology' ? 'selected' : ''}>Psychology</option>
                                </select>
                            </div>
                        </div>
                        
                        <div class="col-12">
                            <div class="mb-3">
                                <label for="description" class="form-label">Description</label>
                                <textarea class="form-control" id="description" name="description" rows="5" required>${book.description}</textarea>
                            </div>
                        </div>
                    </div>
                    
                    <div class="d-flex justify-content-end">
                        <a href="${pageContext.request.contextPath}/admin/books" class="btn btn-secondary me-2">Cancel</a>
                        <button type="submit" class="btn btn-primary">Update Book</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        document.getElementById('coverImage').addEventListener('change', function(e) {
            const file = e.target.files[0];
            if (file) {
                const reader = new FileReader();
                reader.onload = function(e) {
                    document.getElementById('preview').src = e.target.result;
                }
                reader.readAsDataURL(file);
            }
        });
    </script>
</body>
</html>
