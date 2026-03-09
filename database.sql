-- =====================================================
-- FIGHT CLUB DATABASE SCHEMA
-- =====================================================

-- Create Database
CREATE DATABASE IF NOT EXISTS fight_club;
USE fight_club;

-- =====================================================
-- FIGHTER SERVICE TABLES
-- =====================================================

CREATE TABLE IF NOT EXISTS fighter (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    weight_class VARCHAR(50),
    birth_date DATE,
    nationality VARCHAR(100),
    experience_years INT DEFAULT 0,
    skill_level INT CHECK (skill_level >= 0 AND skill_level <= 10),
    total_wins INT DEFAULT 0,
    total_losses INT DEFAULT 0,
    total_draws INT DEFAULT 0,
    status VARCHAR(50) DEFAULT 'ACTIVE',
    creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_update TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS fighter_stats (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    fighter_id BIGINT NOT NULL,
    average_fight_duration INT,
    knockout_ratio DECIMAL(5, 2),
    win_ratio DECIMAL(5, 2),
    submission_wins INT DEFAULT 0,
    knockout_wins INT DEFAULT 0,
    decision_wins INT DEFAULT 0,
    creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (fighter_id) REFERENCES fighter(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS fighter_achievements (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    fighter_id BIGINT NOT NULL,
    achievement_name VARCHAR(255) NOT NULL,
    achieved_date DATE,
    description TEXT,
    creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (fighter_id) REFERENCES fighter(id) ON DELETE CASCADE
);

-- =====================================================
-- FIGHT SERVICE TABLES
-- =====================================================

CREATE TABLE IF NOT EXISTS fight (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    fighter_1_id BIGINT NOT NULL,
    fighter_2_id BIGINT NOT NULL,
    winner_id BIGINT,
    status VARCHAR(50) DEFAULT 'PENDING',
    fight_type VARCHAR(50),
    scheduled_date DATETIME,
    start_date DATETIME,
    end_date DATETIME,
    duration_minutes INT,
    rounds INT DEFAULT 3,
    result_type VARCHAR(50),
    creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_update TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (fighter_1_id) REFERENCES fighter(id) ON DELETE RESTRICT,
    FOREIGN KEY (fighter_2_id) REFERENCES fighter(id) ON DELETE RESTRICT,
    FOREIGN KEY (winner_id) REFERENCES fighter(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS fight_history (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    fight_id BIGINT NOT NULL,
    fighter_id BIGINT NOT NULL,
    round_number INT,
    event_type VARCHAR(100),
    event_description TEXT,
    event_timestamp DATETIME,
    creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (fight_id) REFERENCES fight(id) ON DELETE CASCADE,
    FOREIGN KEY (fighter_id) REFERENCES fighter(id) ON DELETE RESTRICT
);

CREATE TABLE IF NOT EXISTS fight_rules (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    fight_id BIGINT NOT NULL,
    rule_name VARCHAR(255) NOT NULL,
    rule_description TEXT,
    rule_type VARCHAR(50),
    creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (fight_id) REFERENCES fight(id) ON DELETE CASCADE
);

-- =====================================================
-- TOURNAMENT SERVICE TABLES
-- =====================================================

CREATE TABLE IF NOT EXISTS tournament (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    tournament_type VARCHAR(50),
    max_participants INT,
    start_date DATE,
    end_date DATE,
    status VARCHAR(50) DEFAULT 'PLANNING',
    location VARCHAR(255),
    prize_pool DECIMAL(12, 2),
    winner_id BIGINT,
    total_participants INT DEFAULT 0,
    creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_update TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS tournament_participant (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    tournament_id BIGINT NOT NULL,
    fighter_id BIGINT NOT NULL,
    seed INT NOT NULL,
    status VARCHAR(50) DEFAULT 'ACTIVE',
    wins_count INT DEFAULT 0,
    losses_count INT DEFAULT 0,
    creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (tournament_id) REFERENCES tournament(id) ON DELETE CASCADE,
    FOREIGN KEY (fighter_id) REFERENCES fighter(id) ON DELETE RESTRICT,
    UNIQUE KEY unique_tournament_fighter (tournament_id, fighter_id)
);

CREATE TABLE IF NOT EXISTS tournament_bracket (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    tournament_id BIGINT NOT NULL,
    round_number INT NOT NULL,
    match_number INT NOT NULL,
    fighter_1_id BIGINT,
    fighter_2_id BIGINT,
    fight_id BIGINT,
    winner_id BIGINT,
    status VARCHAR(50) DEFAULT 'PENDING',
    creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_update TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (tournament_id) REFERENCES tournament(id) ON DELETE CASCADE,
    FOREIGN KEY (fighter_1_id) REFERENCES fighter(id) ON DELETE SET NULL,
    FOREIGN KEY (fighter_2_id) REFERENCES fighter(id) ON DELETE SET NULL,
    FOREIGN KEY (fight_id) REFERENCES fight(id) ON DELETE SET NULL,
    FOREIGN KEY (winner_id) REFERENCES fighter(id) ON DELETE SET NULL
);

-- =====================================================
-- STATISTICS SERVICE TABLES
-- =====================================================

CREATE TABLE IF NOT EXISTS fighter_ranking (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    fighter_id BIGINT NOT NULL UNIQUE,
    fighter_name VARCHAR(100),
    rank INT NOT NULL,
    rating_points DECIMAL(10, 2),
    total_fights INT DEFAULT 0,
    wins_count INT DEFAULT 0,
    losses_count INT DEFAULT 0,
    win_percentage DECIMAL(5, 2),
    creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_update TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (fighter_id) REFERENCES fighter(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS leaderboard (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    fighter_id BIGINT NOT NULL,
    fighter_name VARCHAR(100),
    `position` INT,
    total_wins INT DEFAULT 0,
    total_losses INT DEFAULT 0,
    total_draws INT DEFAULT 0,
    weight_class VARCHAR(50),
    last_fight_date TIMESTAMP,
    creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (fighter_id) REFERENCES fighter(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS season_statistics (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    season_year INT,
    fighter_id BIGINT NOT NULL,
    fighter_name VARCHAR(100),
    season_wins INT DEFAULT 0,
    season_losses INT DEFAULT 0,
    season_draws INT DEFAULT 0,
    total_fights_this_season INT DEFAULT 0,
    creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (fighter_id) REFERENCES fighter(id) ON DELETE CASCADE
);

-- =====================================================
-- INDEXES
-- =====================================================

CREATE INDEX idx_fighter_status ON fighter(status);
CREATE INDEX idx_fighter_skill_level ON fighter(skill_level);
CREATE INDEX idx_fight_status ON fight(status);
CREATE INDEX idx_fight_scheduled_date ON fight(scheduled_date);
CREATE INDEX idx_fight_winner ON fight(winner_id);
CREATE INDEX idx_tournament_status ON tournament(status);
CREATE INDEX idx_tournament_start_date ON tournament(start_date);
CREATE INDEX idx_ranking_date ON fighter_ranking(ranking_date);
CREATE INDEX idx_leaderboard_position ON leaderboard(current_position);
CREATE INDEX idx_season_stats_fighter ON season_statistics(fighter_id);

-- =====================================================
-- SAMPLE DATA (OPTIONAL)
-- =====================================================

-- Insert sample fighters
INSERT INTO fighter (name, weight_class, birth_date, nationality, experience_years, skill_level, status) VALUES
('Vladimir Petrov', 'HEAVYWEIGHT', '1990-05-15', 'Russia', 10, 9, 'ACTIVE'),
('Silva Santos', 'MIDDLEWEIGHT', '1995-08-22', 'Brazil', 8, 8, 'ACTIVE'),
('John Smith', 'LIGHTWEIGHT', '1998-03-10', 'USA', 5, 7, 'ACTIVE'),
('Zhang Wei', 'WELTERWEIGHT', '1992-11-14', 'China', 9, 8, 'ACTIVE'),
('Ana Kovač', 'FEATHERWEIGHT', '1999-07-25', 'Serbia', 4, 6, 'ACTIVE');
