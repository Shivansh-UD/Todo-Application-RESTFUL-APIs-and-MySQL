
<!-- Here we are importing our jspf files -->
<!-- These jspf files are used to make it easier for us to write code without duplication and a lot of re-write. 
		we just put the common stuff in a jspf file and then import the file wherever we need it.-->
<!-- To know about what jspf files are in detail look at the notes  -->
<%@ include file="common/header.jspf"%>
<%@ include file="common/navigation.jspf"%>
<div class="container">
	<h1>Enter Todo Details</h1>
	<!-- Here we are are making use of the form library using the prefix tag from above -->

	<!-- Now we are mapping this form to the "todo" (todo.java) -->
	<form:form method="post" modelAttribute="todo">

		<fieldset class="mb-3">
			<!-- The first three tags below this line are just for one field which is called description -->
			<form:label path="description">Description</form:label>
			<form:input type="text" path="description" required="required" />
			<!-- The required="required annotation is adding a validation so that we cannot leave that field empty -->
			<form:errors path="description" cssClass="text-warning" />
			<!-- form:errors is used to show the error message that is supposed to pop up once the validation fails. -->
			<!-- we are using a cssClass here to make the error message look better rather than just getting printed on the screen.  -->
		</fieldset>

		<fieldset class="mb-3">
			<!-- The first three tags below this line are just for one field which is called target date -->
			<form:label path="targetDate">Target Date</form:label>
			<form:input type="text" path="targetDate" required="required" />
			<form:errors path="targetDate" cssClass="text-warning" />
		</fieldset>


		<form:input type="hidden" path="id" />
		<form:input type="hidden" path="done" />
		<input type="submit" class="btn btn-success" />

	</form:form>
</div>

<%@ include file="common/footer.jspf"%>
<script type="text/javascript">
			$('#targetDate').datepicker({
			    format: 'yyyy-mm-dd',
			});
		</script>



