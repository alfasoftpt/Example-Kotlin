package pt.alfasoft.recruitment

import jakarta.servlet.http.HttpServletRequest
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping

@Controller
class HomeController(
    private val jdbcTemplate: JdbcTemplate
) {

    @GetMapping("/")
    fun index(
        model: Model,
        request: HttpServletRequest
    ): String {

        val database = jdbcTemplate.queryForObject(
            "SELECT DATABASE()",
            String::class.java
        )

        val databaseTime = jdbcTemplate.queryForObject(
            "SELECT CURRENT_TIMESTAMP()",
            String::class.java
        )

        val result = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM environment_check",
            Int::class.java
        )

        model.addAttribute("status", "CONNECTED")
        model.addAttribute("database", database)
        model.addAttribute("databaseTime", databaseTime)
        model.addAttribute("records", result)
        model.addAttribute("serverPort", request.localPort)

        return "index"
    }
}