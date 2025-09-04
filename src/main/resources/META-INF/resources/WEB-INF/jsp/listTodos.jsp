
<!-- Here we are importing our jspf files -->
<!-- These jspf files are used to make it easier for us to write code without duplication and a lot of re-write. 
		we just put the common stuff in a jspf file and then import the file wherever we need it.-->
<!-- To know about what jspf files are in detail look at the notes  -->
<%@ include file="common/header.jspf"%>
<%@ include file="common/navigation.jspf"%>
<div class="container">
	<h1>Your Todos</h1>

	<table class="table">
		<thead>
			<tr>
				<th>Description</th>
				<th>Target Date</th>
				<th>Is Done?</th>
				<th>Delete Todo</th>
				<th>Update Todo</th>
			</tr>
		</thead>

		<tbody>
			<c:forEach items="${todos}" var="todo">

				<tr>
					<td>${todo.description}</td>
					<td>${todo.targetDate}</td>
					<td>${todo.done}</td>
					<td><a href="delete-todo?id=${todo.id}"
						class="btn btn-warning">DELETE</a></td>
					<!-- This is a example of a query string -->
					<td><a href="update-todo?id=${todo.id}"
						class="btn btn-success">UPDATE</a></td>
					<!-- This is a example of a query string -->

				</tr>


			</c:forEach>
		</tbody>
	</table>
	<a href="add-todo" class="btn btn-success">Add Todo</a>
</div>
<!-- ****WHENEVER WE WANT TO ADD JAVASCRIPT FILES WE TYPICALLY ADD THEM RIGHT BEFORE THE CLOSING TAG OF BODY**** -->
<!-- We use the <script></script> tag to add the javascript files in the css -->
<!-- original path of the files => /META-INF/resources/webjars/bootstrap/5.1.3/js/bootstrap.min.js -->
<!-- original path of the files => /META-INF/resources/webjars/jquery/3.6.0/jquery.min.js -->
<script src="webjars/bootstrap/5.1.3/js/bootstrap.min.js"></script>
<script src="webjars/jquery/3.6.0/jquery.min.js"></script>
</body>
</html>