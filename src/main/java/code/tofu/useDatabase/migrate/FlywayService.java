package code.tofu.useDatabase.migrate;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.output.CleanResult;
import org.flywaydb.core.api.output.MigrateResult;
import org.flywaydb.core.api.output.RepairResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;

/*
    Programmatic implementation of Flyway Service
    The pipeline is set up to run the migration using a separate service instance
 */
@Slf4j
@Service
public class FlywayService {

    @Autowired
    DataSource sqlDataSource;

    @Value("${migrate.script.location}")
    String sqlScriptLocations;

    @Value("${migrate.run-repair}")
    Boolean runRepair;

    Flyway flyway;

    @PostConstruct
    public void initFlyway(){
        flyway = Flyway.configure()
                .dataSource(sqlDataSource)
                .locations(sqlScriptLocations)
                .load();
    }

    public void migrateFlyway(){
        try {
            log.info("Flyway Migration Started");
            MigrateResult migrateResult = flyway.migrate();
            if (migrateResult.migrationsExecuted > 0) {
                log.info("Flyway Migration Completed");
            }
        } catch (Exception e){
            log.error("Error During Flyway Migration",e);
        }
    }

    public void migrateFlywayWithRepair(){
        try {
            if(runRepair){
                repairFlywayHistory();
            }
            log.info("Running Flyway Migration");
            MigrateResult migrateResult = flyway.migrate();
            if (migrateResult.migrationsExecuted > 0) {
                log.info("Flyway Migration Completed");
            }
        } catch (Exception e){
            log.error("Error During Flyway Migration",e);
        }
    }

    // resets entire database. Do not use against your production DB!
    public void cleanupFlywayHistory(){
        CleanResult cleanResult = flyway.clean();
    }

    public void repairFlywayHistory(){
        try {
            log.info("Running Flyway Repair");
            RepairResult repairResult = flyway.repair();
            log.info("Flyway repair Result - Migrations Deleted:{}, Migrations Removed:{}, Migrations Aligned: {}",
                repairResult.migrationsDeleted.size(), repairResult.migrationsRemoved.size(),repairResult.migrationsAligned.size());
        } catch (Exception e){
            log.error("Error During Flyway Repair",e);
        }
    }


}
