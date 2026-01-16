#!/bin/bash
set +e  # Don't exit on first error - we want to continue testing

# Configuration
BASE_URL=${BASE_URL:-"http://localhost:8080"}
EMAIL="test_$(date +%s)@vshape.com"
PASSWORD="Password123!"

# Colors
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

echo -e "${BLUE}╔════════════════════════════════════════╗${NC}"
echo -e "${BLUE}║   V-Shape API Complete Tests Suite    ║${NC}"
echo -e "${BLUE}╔════════════════════════════════════════╗${NC}"
echo "Target: $BASE_URL"
echo "User: $EMAIL"
echo ""

# Helper function to check HTTP status
check_status() {
    local expected=$1
    local actual=$2
    local message=$3
    
    if [ "$actual" -eq "$expected" ]; then
        echo -e "${GREEN}✓${NC} $message (Status: $actual)"
        return 0
    else
        echo -e "${RED}✗${NC} $message (Expected: $expected, Got: $actual)"
        return 1
    fi
}

# Helper function to extract JSON value
extract_json() {
    echo "$1" | jq -r "$2" 2>/dev/null || echo ""
}

# Helper function to safely extract first ID from array
extract_first_id() {
    local json="$1"
    local id=$(echo "$json" | jq -r '.[0].id' 2>/dev/null)
    if [ -z "$id" ] || [ "$id" = "null" ]; then
        echo ""
    else
        echo "$id"
    fi
}

TOTAL_TESTS=0
PASSED_TESTS=0
FAILED_TESTS=0

run_test() {
    TOTAL_TESTS=$((TOTAL_TESTS + 1))
    if "$@"; then
        PASSED_TESTS=$((PASSED_TESTS + 1))
    else
        FAILED_TESTS=$((FAILED_TESTS + 1))
    fi
}

echo -e "\n${YELLOW}═══════════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  1. AUTHENTICATION & USER MANAGEMENT${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════════${NC}\n"

# 1.1 Create User (POST /api/users)
echo "[1.1] Creating new user..."
CREATE_RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/api/users" \
  -H "Content-Type: application/json" \
  -d "{
    \"email\": \"$EMAIL\",
    \"password\": \"$PASSWORD\",
    \"nome\": \"Test User Complete\",
    \"dataNascimento\": \"1990-05-15\",
    \"sexoBiologico\": \"MASCULINO\",
    \"alturaCm\": 175
  }")

HTTP_CODE=$(echo "$CREATE_RESPONSE" | tail -n1)
BODY=$(echo "$CREATE_RESPONSE" | head -n -1)
run_test check_status 201 "$HTTP_CODE" "POST /api/users - Create user"

USER_ID=$(extract_json "$BODY" '.id')
echo "   User ID: $USER_ID"

# 1.2 Login (POST /api/auth/login)
echo -e "\n[1.2] Logging in..."
LOGIN_RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/api/auth/login" \
  -H "Content-Type: application/json" \
  -d "{
    \"email\": \"$EMAIL\",
    \"password\": \"$PASSWORD\"
  }")

HTTP_CODE=$(echo "$LOGIN_RESPONSE" | tail -n1)
BODY=$(echo "$LOGIN_RESPONSE" | head -n -1)
run_test check_status 200 "$HTTP_CODE" "POST /api/auth/login - Login"

TOKEN=$(extract_json "$BODY" '.token')
echo "   Token acquired (${TOKEN:0:20}...)"

# 1.3 Get User by ID (GET /api/users/{id})
echo -e "\n[1.3] Getting user by ID..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/users/$USER_ID" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/users/{id} - Get user"

# 1.4 Get User Dashboard (GET /api/users/{id}/dashboard)
echo -e "\n[1.4] Getting user dashboard..."
DASHBOARD_RESPONSE=$(curl -s -w "\n%{http_code}" -X GET "$BASE_URL/api/users/$USER_ID/dashboard" \
  -H "Authorization: Bearer $TOKEN")
HTTP_CODE=$(echo "$DASHBOARD_RESPONSE" | tail -n1)
run_test check_status 200 "$HTTP_CODE" "GET /api/users/{id}/dashboard - Get dashboard"

# 1.5 Update User Profile (PUT /api/users/{id}/profile)
echo -e "\n[1.5] Updating user profile..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X PUT "$BASE_URL/api/users/$USER_ID/profile" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"nome\": \"Test User Updated\",
    \"dataNascimento\": \"1990-05-15\",
    \"sexoBiologico\": \"MASCULINO\",
    \"alturaCm\": 176
  }")
run_test check_status 200 "$HTTP_CODE" "PUT /api/users/{id}/profile - Update profile"

# 1.6 Update User Preferences (PUT /api/users/{id}/preferences)
echo -e "\n[1.6] Updating user preferences..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X PUT "$BASE_URL/api/users/$USER_ID/preferences" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"notificacoesAtivas\": true,
    \"horarioTreinoPreferido\": \"07:00:00\"
  }")
run_test check_status 200 "$HTTP_CODE" "PUT /api/users/{id}/preferences - Update preferences"

echo -e "\n${YELLOW}═══════════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  2. USER GOALS${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════════${NC}\n"

# 2.1 Add Goal (POST /api/users/{id}/goals)
echo "[2.1] Adding user goal..."
GOAL_RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/api/users/$USER_ID/goals" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"tipo\": \"HIPERTROFIA\",
    \"descricao\": \"Ganhar massa muscular\"
  }")
HTTP_CODE=$(echo "$GOAL_RESPONSE" | tail -n1)
BODY=$(echo "$GOAL_RESPONSE" | head -n -1)
run_test check_status 201 "$HTTP_CODE" "POST /api/users/{id}/goals - Add goal"

GOAL_ID=$(extract_json "$BODY" '.id')
echo "   Goal ID: $GOAL_ID"

# 2.2 List User Goals (GET /api/users/{id}/goals)
echo -e "\n[2.2] Listing user goals..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/users/$USER_ID/goals" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/users/{id}/goals - List goals"

# 2.3 Activate Goal (PUT /api/users/goals/{goalId}/activate)
echo -e "\n[2.3] Activating goal..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X PUT "$BASE_URL/api/users/goals/$GOAL_ID/activate" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "PUT /api/users/goals/{goalId}/activate - Activate goal"

# 2.4 Get Active Goal (GET /api/users/{id}/goals/active)
echo -e "\n[2.4] Getting active goal..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/users/$USER_ID/goals/active" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/users/{id}/goals/active - Get active goal"

echo -e "\n${YELLOW}═══════════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  3. BODY RECORDS${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════════${NC}\n"

# 3.1 Add Body Record (POST /api/users/{id}/body-records)
echo "[3.1] Adding body record..."
BODY_RECORD_RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/api/users/$USER_ID/body-records" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"pesoKg\": 75.5,
    \"cinturaCm\": 85.0,
    \"quadrilCm\": 95.0,
    \"peitoCm\": 100.0,
    \"bracoCm\": 35.0,
    \"pernaCm\": 55.0
  }")
HTTP_CODE=$(echo "$BODY_RECORD_RESPONSE" | tail -n1)
run_test check_status 201 "$HTTP_CODE" "POST /api/users/{id}/body-records - Add body record"

# 3.2 Get Latest Body Record (GET /api/users/{id}/body-records/latest)
echo -e "\n[3.2] Getting latest body record..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/users/$USER_ID/body-records/latest" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/users/{id}/body-records/latest - Get latest"

# 3.3 Get Body Records History (GET /api/users/{id}/body-records/history)
echo -e "\n[3.3] Getting body records history..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/users/$USER_ID/body-records/history" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/users/{id}/body-records/history - Get history"

echo -e "\n${YELLOW}═══════════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  4. SUBSCRIPTION MANAGEMENT${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════════${NC}\n"

# 4.1 Get Current Subscription (GET /api/subscriptions/me) - Should be null initially
echo "[4.1] Getting current subscription (should be null)..."
SUB_RESPONSE=$(curl -s -w "\n%{http_code}" -X GET "$BASE_URL/api/subscriptions/me" \
  -H "Authorization: Bearer $TOKEN")
HTTP_CODE=$(echo "$SUB_RESPONSE" | tail -n1)
BODY=$(echo "$SUB_RESPONSE" | head -n -1)
run_test check_status 200 "$HTTP_CODE" "GET /api/subscriptions/me - Get subscription"
if [ "$BODY" = "null" ] || [ -z "$BODY" ]; then
    echo -e "${GREEN}   ✓${NC} No subscription yet (expected)"
fi

# 4.2 Test Premium Access WITHOUT subscription (should fail)
echo -e "\n[4.2] Testing premium access without subscription..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/ai/daily-tip" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 403 "$HTTP_CODE" "GET /api/ai/daily-tip - Blocked without premium"

# 4.3 Create Premium Subscription (POST /api/subscriptions/premium)
echo -e "\n[4.3] Creating premium subscription..."
SUB_RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/api/subscriptions/premium" \
  -H "Authorization: Bearer $TOKEN")
HTTP_CODE=$(echo "$SUB_RESPONSE" | tail -n1)
BODY=$(echo "$SUB_RESPONSE" | head -n -1)
run_test check_status 201 "$HTTP_CODE" "POST /api/subscriptions/premium - Create subscription"

SUB_TYPE=$(extract_json "$BODY" '.type')
SUB_STATUS=$(extract_json "$BODY" '.status')
SUB_CHARGE_ID=$(extract_json "$BODY" '.chargeId')
echo "   Subscription: $SUB_TYPE ($SUB_STATUS)"
echo "   Charge ID: $SUB_CHARGE_ID"

# 4.4 Simulate webhook payment confirmation (POST /api/subscriptions/webhook/pagseguro)
echo -e "\n[4.4] Simulating payment confirmation via webhook..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X POST "$BASE_URL/api/subscriptions/webhook/pagseguro" \
  -H "Content-Type: application/json" \
  -d "{
    \"chargeId\": \"$SUB_CHARGE_ID\",
    \"status\": \"PAID\"
  }")
run_test check_status 200 "$HTTP_CODE" "POST /api/subscriptions/webhook/pagseguro - Payment confirmed"

# 4.5 Verify subscription is now active
echo -e "\n[4.5] Verifying subscription is active after payment..."
SUB_RESPONSE=$(curl -s -w "\n%{http_code}" -X GET "$BASE_URL/api/subscriptions/me" \
  -H "Authorization: Bearer $TOKEN")
HTTP_CODE=$(echo "$SUB_RESPONSE" | tail -n1)
BODY=$(echo "$SUB_RESPONSE" | head -n -1)
run_test check_status 200 "$HTTP_CODE" "GET /api/subscriptions/me - Verify active subscription"

IS_ACTIVE=$(extract_json "$BODY" '.active')
SUB_STATUS=$(extract_json "$BODY" '.status')
if [ "$IS_ACTIVE" = "true" ] && [ "$SUB_STATUS" = "ACTIVE" ]; then
    echo -e "${GREEN}   ✓${NC} Subscription is ACTIVE"
else
    echo -e "${YELLOW}   !${NC} Subscription Status: $SUB_STATUS (Active: $IS_ACTIVE)"
fi

echo -e "\n${YELLOW}═══════════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  5. AI ENDPOINTS (Premium)${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════════${NC}\n"

# 5.1 Get Daily Tip (GET /api/ai/daily-tip) - Premium
echo "[5.1] Getting daily tip (premium)..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/ai/daily-tip" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/ai/daily-tip - Get daily tip"

# 5.2 Get Daily Report (GET /api/ai/report/daily) - Premium
echo -e "\n[5.2] Getting daily report (premium)..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/ai/report/daily" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/ai/report/daily - Get daily report"

# 5.3 Get Weekly Report (GET /api/ai/report/weekly) - Premium
echo -e "\n[5.3] Getting weekly report (premium)..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/ai/report/weekly" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/ai/report/weekly - Get weekly report"

echo -e "\n${YELLOW}═══════════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  6. ALIMENTOS (Foods)${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════════${NC}\n"

# 6.1 List All Foods (GET /api/alimentos)
echo "[6.1] Listing all foods..."
ALIMENTOS_RESPONSE=$(curl -s -w "\n%{http_code}" -X GET "$BASE_URL/api/alimentos" \
  -H "Authorization: Bearer $TOKEN")
HTTP_CODE=$(echo "$ALIMENTOS_RESPONSE" | tail -n1)
BODY=$(echo "$ALIMENTOS_RESPONSE" | head -n -1)
run_test check_status 200 "$HTTP_CODE" "GET /api/alimentos - List all foods"

FIRST_ALIMENTO_ID=$(extract_json "$BODY" '.[0].id // empty')
if [ -z "$FIRST_ALIMENTO_ID" ] || [ "$FIRST_ALIMENTO_ID" = "null" ]; then
    echo -e "${YELLOW}   !${NC} No foods in database, skipping ID-based tests"
    SKIP_ALIMENTO_TESTS=true
else
    echo "   First Food ID: $FIRST_ALIMENTO_ID"
    SKIP_ALIMENTO_TESTS=false
fi

# 6.2 List Standard Foods (GET /api/alimentos/padroes)
echo -e "\n[6.2] Listing standard foods..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/alimentos/padroes" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/alimentos/padroes - List standard foods"

# 6.3 Search Foods by Name (GET /api/alimentos/buscar?nome=)
echo -e "\n[6.3] Searching foods by name..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/alimentos/buscar?nome=arroz" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/alimentos/buscar?nome=arroz - Search by name"

# 6.4 Get Food by Category (GET /api/alimentos/categoria/{categoria})
echo -e "\n[6.4] Getting foods by category..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/alimentos/categoria/CARBOIDRATO" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/alimentos/categoria/{categoria} - Get by category"

# 6.5 Get Food by ID (GET /api/alimentos/{id})
echo -e "\n[6.5] Getting food by ID..."
if [ "$SKIP_ALIMENTO_TESTS" = "true" ]; then
    echo -e "${YELLOW}   ⊘${NC} Skipped (no foods in database)"
    TOTAL_TESTS=$((TOTAL_TESTS + 1))
else
    HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/alimentos/$FIRST_ALIMENTO_ID" \
      -H "Authorization: Bearer $TOKEN")
    run_test check_status 200 "$HTTP_CODE" "GET /api/alimentos/{id} - Get food by ID"
fi

# 6.6 Create Custom Food (POST /api/alimentos) - Premium
echo -e "\n[6.6] Creating custom food (premium)..."
CUSTOM_ALIMENTO_RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/api/alimentos" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"nome\": \"Custom Food Test\",
    \"categoria\": \"PROTEINA\",
    \"caloriasPor100g\": 150.0,
    \"proteinasPor100g\": 25.0,
    \"carboidratosPor100g\": 5.0,
    \"gordurasPor100g\": 3.0
  }")
HTTP_CODE=$(echo "$CUSTOM_ALIMENTO_RESPONSE" | tail -n1)
BODY=$(echo "$CUSTOM_ALIMENTO_RESPONSE" | head -n -1)
run_test check_status 201 "$HTTP_CODE" "POST /api/alimentos - Create custom food"

CUSTOM_ALIMENTO_ID=$(extract_json "$BODY" '.id')
echo "   Custom Food ID: $CUSTOM_ALIMENTO_ID"

# 6.7 Delete Custom Food (DELETE /api/alimentos/{id}) - Premium
echo -e "\n[6.7] Deleting custom food (premium)..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X DELETE "$BASE_URL/api/alimentos/$CUSTOM_ALIMENTO_ID" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 204 "$HTTP_CODE" "DELETE /api/alimentos/{id} - Delete custom food"

echo -e "\n${YELLOW}═══════════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  7. REFEIÇÕES (Meals)${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════════${NC}\n"

# 7.1 List All Meals (GET /api/refeicoes)
echo "[7.1] Listing all meals..."
REFEICOES_RESPONSE=$(curl -s -w "\n%{http_code}" -X GET "$BASE_URL/api/refeicoes" \
  -H "Authorization: Bearer $TOKEN")
HTTP_CODE=$(echo "$REFEICOES_RESPONSE" | tail -n1)
BODY=$(echo "$REFEICOES_RESPONSE" | head -n -1)
run_test check_status 200 "$HTTP_CODE" "GET /api/refeicoes - List all meals"

FIRST_REFEICAO_ID=$(extract_json "$BODY" '.[0].id // empty')
if [ -z "$FIRST_REFEICAO_ID" ] || [ "$FIRST_REFEICAO_ID" = "null" ]; then
    echo -e "${YELLOW}   !${NC} No meals in database, skipping ID-based tests"
    SKIP_REFEICAO_TESTS=true
else
    echo "   First Meal ID: $FIRST_REFEICAO_ID"
    SKIP_REFEICAO_TESTS=false
fi

# 7.2 List Standard Meals (GET /api/refeicoes/padroes)
echo -e "\n[7.2] Listing standard meals..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/refeicoes/padroes" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/refeicoes/padroes - List standard meals"

# 7.3 Get Meal by ID (GET /api/refeicoes/{id})
echo -e "\n[7.3] Getting meal by ID..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/refeicoes/$FIRST_REFEICAO_ID" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/refeicoes/{id} - Get meal by ID"

# 7.4 Create Custom Meal (POST /api/refeicoes)
echo -e "\n[7.4] Creating custom meal..."
CUSTOM_REFEICAO_RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/api/refeicoes" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"nome\": \"Custom Meal Test\",
    \"horarioSugerido\": \"12:00:00\"
  }")
HTTP_CODE=$(echo "$CUSTOM_REFEICAO_RESPONSE" | tail -n1)
BODY=$(echo "$CUSTOM_REFEICAO_RESPONSE" | head -n -1)
run_test check_status 201 "$HTTP_CODE" "POST /api/refeicoes - Create custom meal"

CUSTOM_REFEICAO_ID=$(extract_json "$BODY" '.id')
echo "   Custom Meal ID: $CUSTOM_REFEICAO_ID"

# 7.5 Add Food to Meal (POST /api/refeicoes/{id}/alimentos) - Premium
echo -e "\n[7.5] Adding food to meal (premium)..."
if [ "$SKIP_ALIMENTO_TESTS" = "true" ]; then
    echo -e "${YELLOW}   ⊘${NC} Skipped (no foods in database)"
    TOTAL_TESTS=$((TOTAL_TESTS + 2))  # Skips this and next test
else
    ADD_ALIMENTO_RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/api/refeicoes/$CUSTOM_REFEICAO_ID/alimentos" \
      -H "Authorization: Bearer $TOKEN" \
      -H "Content-Type: application/json" \
      -d "{
        \"alimentoId\": \"$FIRST_ALIMENTO_ID\",
        \"quantidadeGramas\": 150.0
      }")
    HTTP_CODE=$(echo "$ADD_ALIMENTO_RESPONSE" | tail -n1)
    BODY=$(echo "$ADD_ALIMENTO_RESPONSE" | head -n -1)
    run_test check_status 201 "$HTTP_CODE" "POST /api/refeicoes/{id}/alimentos - Add food to meal"

    ALIMENTO_REFEICAO_ID=$(extract_json "$BODY" '.id')
    echo "   AlimentoRefeicao ID: $ALIMENTO_REFEICAO_ID"

    # 7.6 Remove Food from Meal (DELETE /api/refeicoes/{id}/alimentos/{alimentoRefeicaoId}) - Premium
    echo -e "\n[7.6] Removing food from meal (premium)..."
    HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X DELETE "$BASE_URL/api/refeicoes/$CUSTOM_REFEICAO_ID/alimentos/$ALIMENTO_REFEICAO_ID" \
      -H "Authorization: Bearer $TOKEN")
    run_test check_status 204 "$HTTP_CODE" "DELETE /api/refeicoes/{id}/alimentos/{alimentoRefeicaoId} - Remove food"
fi

# 7.7 Delete Custom Meal (DELETE /api/refeicoes/{id}) - Premium
echo -e "\n[7.7] Deleting custom meal (premium)..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X DELETE "$BASE_URL/api/refeicoes/$CUSTOM_REFEICAO_ID" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 204 "$HTTP_CODE" "DELETE /api/refeicoes/{id} - Delete custom meal"

echo -e "\n${YELLOW}═══════════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  8. DIETAS (Diets)${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════════${NC}\n"

# 8.1 List Standard Diets (GET /api/diet/dietas/padroes)
echo "[8.1] Listing standard diets..."
DIETAS_RESPONSE=$(curl -s -w "\n%{http_code}" -X GET "$BASE_URL/api/diet/dietas/padroes" \
  -H "Authorization: Bearer $TOKEN")
HTTP_CODE=$(echo "$DIETAS_RESPONSE" | tail -n1)
BODY=$(echo "$DIETAS_RESPONSE" | head -n -1)
run_test check_status 200 "$HTTP_CODE" "GET /api/diet/dietas/padroes - List standard diets"

FIRST_DIETA_ID=$(extract_json "$BODY" '.[0].id // empty')
echo "   First Diet ID: $FIRST_DIETA_ID"

# 8.2 List Standard Diets by Goal (GET /api/diet/dietas/padroes/objetivo/{objetivo})
echo -e "\n[8.2] Listing standard diets by goal..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/diet/dietas/padroes/objetivo/HIPERTROFIA" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/diet/dietas/padroes/objetivo/{objetivo} - Filter by goal"

# 8.3 List All Available Diets (GET /api/diet/dietas)
echo -e "\n[8.3] Listing all available diets..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/diet/dietas" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/diet/dietas - List all available diets"

# 8.4 List My Custom Diets (GET /api/diet/dietas/minhas)
echo -e "\n[8.4] Listing my custom diets..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/diet/dietas/minhas" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/diet/dietas/minhas - List my diets"

# 8.5 List Active Diets (GET /api/diet/dietas/ativas)
echo -e "\n[8.5] Listing active diets..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/diet/dietas/ativas" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/diet/dietas/ativas - List active diets"

# 8.6 Get Diet by ID (GET /api/diet/dietas/{id})
echo -e "\n[8.6] Getting diet by ID..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/diet/dietas/$FIRST_DIETA_ID" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/diet/dietas/{id} - Get diet by ID"

# 8.7 Create Custom Diet (POST /api/diet/dietas)
echo -e "\n[8.7] Creating custom diet..."
CUSTOM_DIETA_RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/api/diet/dietas" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"nome\": \"Custom Diet Test\",
    \"objetivo\": \"HIPERTROFIA\",
    \"descricao\": \"Test custom diet\",
    \"caloriasTotais\": 2500.0,
    \"refeicaoIds\": []
  }")
HTTP_CODE=$(echo "$CUSTOM_DIETA_RESPONSE" | tail -n1)
BODY=$(echo "$CUSTOM_DIETA_RESPONSE" | head -n -1)
run_test check_status 201 "$HTTP_CODE" "POST /api/diet/dietas - Create custom diet"

CUSTOM_DIETA_ID=$(extract_json "$BODY" '.id')
echo "   Custom Diet ID: $CUSTOM_DIETA_ID"

# 8.8 Update Custom Diet (PUT /api/diet/dietas/{id}) - Premium
echo -e "\n[8.8] Updating custom diet (premium)..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X PUT "$BASE_URL/api/diet/dietas/$CUSTOM_DIETA_ID" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"nome\": \"Custom Diet Test Updated\",
    \"objetivo\": \"HIPERTROFIA\",
    \"descricao\": \"Updated description\",
    \"caloriasTotais\": 2600.0,
    \"refeicaoIds\": []
  }")
run_test check_status 200 "$HTTP_CODE" "PUT /api/diet/dietas/{id} - Update diet"

# 8.9 Add Diet to Routine (POST /api/diet/dietas/{dietaId}/adicionar)
echo -e "\n[8.9] Adding diet to routine..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X POST "$BASE_URL/api/diet/dietas/$FIRST_DIETA_ID/adicionar" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "POST /api/diet/dietas/{dietaId}/adicionar - Add to routine"

# 8.10 Remove Diet from Routine (DELETE /api/diet/dietas/{dietaId}/remover)
echo -e "\n[8.10] Removing diet from routine..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X DELETE "$BASE_URL/api/diet/dietas/$FIRST_DIETA_ID/remover" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 204 "$HTTP_CODE" "DELETE /api/diet/dietas/{dietaId}/remover - Remove from routine"

# 8.11 Delete Custom Diet (DELETE /api/diet/dietas/{id})
echo -e "\n[8.11] Deleting custom diet..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X DELETE "$BASE_URL/api/diet/dietas/$CUSTOM_DIETA_ID" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 204 "$HTTP_CODE" "DELETE /api/diet/dietas/{id} - Delete diet"

echo -e "\n${YELLOW}═══════════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  9. EXERCÍCIOS (Exercises)${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════════${NC}\n"

# 9.1 List All Exercises (GET /api/workout/exercicios)
echo "[9.1] Listing all exercises..."
EXERCICIOS_RESPONSE=$(curl -s -w "\n%{http_code}" -X GET "$BASE_URL/api/workout/exercicios" \
  -H "Authorization: Bearer $TOKEN")
HTTP_CODE=$(echo "$EXERCICIOS_RESPONSE" | tail -n1)
BODY=$(echo "$EXERCICIOS_RESPONSE" | head -n -1)
run_test check_status 200 "$HTTP_CODE" "GET /api/workout/exercicios - List all exercises"

FIRST_EXERCICIO_ID=$(extract_json "$BODY" '.[0].id // empty')
echo "   First Exercise ID: $FIRST_EXERCICIO_ID"

# 9.2 List Standard Exercises (GET /api/workout/exercicios/padroes)
echo -e "\n[9.2] Listing standard exercises..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/workout/exercicios/padroes" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/workout/exercicios/padroes - List standard exercises"

# 9.3 Get Exercise by ID (GET /api/workout/exercicios/{id})
echo -e "\n[9.3] Getting exercise by ID..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/workout/exercicios/$FIRST_EXERCICIO_ID" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/workout/exercicios/{id} - Get exercise by ID"

# 9.4 Search Exercises by Muscle (GET /api/workout/exercicios/musculo/{musculoAlvo})
echo -e "\n[9.4] Searching exercises by muscle..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/workout/exercicios/musculo/PEITO" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/workout/exercicios/musculo/{musculoAlvo} - Search by muscle"

# 9.5 Search Exercises by Equipment (GET /api/workout/exercicios/equipamento/{equipamento})
echo -e "\n[9.5] Searching exercises by equipment..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/workout/exercicios/equipamento/BARRA" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/workout/exercicios/equipamento/{equipamento} - Search by equipment"

# 9.6 Create Custom Exercise (POST /api/workout/exercicios)
echo -e "\n[9.6] Creating custom exercise..."
CUSTOM_EXERCICIO_RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/api/workout/exercicios" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"nome\": \"Custom Exercise Test\",
    \"musculoAlvo\": \"PEITO\",
    \"descricao\": \"Test exercise\",
    \"equipamento\": \"HALTERES\"
  }")
HTTP_CODE=$(echo "$CUSTOM_EXERCICIO_RESPONSE" | tail -n1)
BODY=$(echo "$CUSTOM_EXERCICIO_RESPONSE" | head -n -1)
run_test check_status 201 "$HTTP_CODE" "POST /api/workout/exercicios - Create custom exercise"

CUSTOM_EXERCICIO_ID=$(extract_json "$BODY" '.id')
echo "   Custom Exercise ID: $CUSTOM_EXERCICIO_ID"

# 9.7 Delete Custom Exercise (DELETE /api/workout/exercicios/{id})
echo -e "\n[9.7] Deleting custom exercise..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X DELETE "$BASE_URL/api/workout/exercicios/$CUSTOM_EXERCICIO_ID" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 204 "$HTTP_CODE" "DELETE /api/workout/exercicios/{id} - Delete exercise"

echo -e "\n${YELLOW}═══════════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  10. TREINOS (Workouts)${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════════${NC}\n"

# 10.1 List Standard Workouts (GET /api/workout/treinos/padroes)
echo "[10.1] Listing standard workouts..."
TREINOS_RESPONSE=$(curl -s -w "\n%{http_code}" -X GET "$BASE_URL/api/workout/treinos/padroes" \
  -H "Authorization: Bearer $TOKEN")
HTTP_CODE=$(echo "$TREINOS_RESPONSE" | tail -n1)
BODY=$(echo "$TREINOS_RESPONSE" | head -n -1)
run_test check_status 200 "$HTTP_CODE" "GET /api/workout/treinos/padroes - List standard workouts"

FIRST_TREINO_ID=$(extract_json "$BODY" '.[0].id // empty')
echo "   First Workout ID: $FIRST_TREINO_ID"

# 10.2 List Standard Workouts by Goal (GET /api/workout/treinos/padroes/objetivo/{objetivo})
echo -e "\n[10.2] Listing standard workouts by goal..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/workout/treinos/padroes/objetivo/HIPERTROFIA" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/workout/treinos/padroes/objetivo/{objetivo} - Filter by goal"

# 10.3 List All Available Workouts (GET /api/workout/treinos)
echo -e "\n[10.3] Listing all available workouts..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/workout/treinos" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/workout/treinos - List all available workouts"

# 10.4 List My Custom Workouts (GET /api/workout/treinos/meus)
echo -e "\n[10.4] Listing my custom workouts..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/workout/treinos/meus" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/workout/treinos/meus - List my workouts"

# 10.5 List Active Workouts (GET /api/workout/treinos/ativos)
echo -e "\n[10.5] Listing active workouts..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/workout/treinos/ativos" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/workout/treinos/ativos - List active workouts"

# 10.6 Get Workout by ID (GET /api/workout/treinos/{id})
echo -e "\n[10.6] Getting workout by ID..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/workout/treinos/$FIRST_TREINO_ID" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "GET /api/workout/treinos/{id} - Get workout by ID"

# 10.7 Create Custom Workout (POST /api/workout/treinos)
echo -e "\n[10.7] Creating custom workout..."
CUSTOM_TREINO_RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/api/workout/treinos" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"nome\": \"Custom Workout Test\",
    \"objetivo\": \"HIPERTROFIA\",
    \"descricao\": \"Test workout\",
    \"exercicios\": []
  }")
HTTP_CODE=$(echo "$CUSTOM_TREINO_RESPONSE" | tail -n1)
BODY=$(echo "$CUSTOM_TREINO_RESPONSE" | head -n -1)
run_test check_status 201 "$HTTP_CODE" "POST /api/workout/treinos - Create custom workout"

CUSTOM_TREINO_ID=$(extract_json "$BODY" '.id')
echo "   Custom Workout ID: $CUSTOM_TREINO_ID"

# 10.8 Update Custom Workout (PUT /api/workout/treinos/{id}) - Premium
echo -e "\n[10.8] Updating custom workout (premium)..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X PUT "$BASE_URL/api/workout/treinos/$CUSTOM_TREINO_ID" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d "{
    \"nome\": \"Custom Workout Test Updated\",
    \"objetivo\": \"HIPERTROFIA\",
    \"descricao\": \"Updated description\",
    \"exercicios\": []
  }")
run_test check_status 200 "$HTTP_CODE" "PUT /api/workout/treinos/{id} - Update workout"

# 10.9 Add Workout to Routine (POST /api/workout/treinos/{treinoId}/adicionar)
echo -e "\n[10.9] Adding workout to routine..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X POST "$BASE_URL/api/workout/treinos/$FIRST_TREINO_ID/adicionar" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 200 "$HTTP_CODE" "POST /api/workout/treinos/{treinoId}/adicionar - Add to routine"

# 10.10 Remove Workout from Routine (DELETE /api/workout/treinos/{treinoId}/remover)
echo -e "\n[10.10] Removing workout from routine..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X DELETE "$BASE_URL/api/workout/treinos/$FIRST_TREINO_ID/remover" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 204 "$HTTP_CODE" "DELETE /api/workout/treinos/{treinoId}/remover - Remove from routine"

# 10.11 Delete Custom Workout (DELETE /api/workout/treinos/{id})
echo -e "\n[10.11] Deleting custom workout..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X DELETE "$BASE_URL/api/workout/treinos/$CUSTOM_TREINO_ID" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 204 "$HTTP_CODE" "DELETE /api/workout/treinos/{id} - Delete workout"

echo -e "\n${YELLOW}═══════════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  11. PASSWORD RECOVERY${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════════${NC}\n"

# 11.1 Forgot Password (POST /api/auth/forgot-password)
echo "[11.1] Requesting password reset..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X POST "$BASE_URL/api/auth/forgot-password" \
  -H "Content-Type: application/json" \
  -d "{
    \"email\": \"$EMAIL\"
  }")
run_test check_status 204 "$HTTP_CODE" "POST /api/auth/forgot-password - Request password reset"

# Note: Cannot test reset-password without a real token from email

echo -e "\n${YELLOW}═══════════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  12. SUBSCRIPTION CANCELLATION & PREMIUM REVALIDATION${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════════${NC}\n"

# 12.1 Cancel Subscription (DELETE /api/subscriptions/cancel)
echo "[12.1] Canceling subscription..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X DELETE "$BASE_URL/api/subscriptions/cancel" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 204 "$HTTP_CODE" "DELETE /api/subscriptions/cancel - Cancel subscription"

# 12.2 Test Premium Access after cancellation (should fail)
echo -e "\n[12.2] Testing premium access after cancellation..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/ai/daily-tip" \
  -H "Authorization: Bearer $TOKEN")
run_test check_status 403 "$HTTP_CODE" "GET /api/ai/daily-tip - Blocked after cancellation"

# 12.3 Verify subscription is cancelled
echo -e "\n[12.3] Verifying subscription is cancelled..."
SUB_RESPONSE=$(curl -s -w "\n%{http_code}" -X GET "$BASE_URL/api/subscriptions/me" \
  -H "Authorization: Bearer $TOKEN")
HTTP_CODE=$(echo "$SUB_RESPONSE" | tail -n1)
BODY=$(echo "$SUB_RESPONSE" | head -n -1)
run_test check_status 200 "$HTTP_CODE" "GET /api/subscriptions/me - Verify cancelled subscription"

SUB_STATUS=$(extract_json "$BODY" '.status')
IS_ACTIVE=$(extract_json "$BODY" '.active')
echo "   Subscription Status: $SUB_STATUS (Active: $IS_ACTIVE)"

echo -e "\n${YELLOW}═══════════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  13. UNAUTHORIZED ACCESS TESTS${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════════${NC}\n"

# 13.1 Access protected endpoint without token
echo "[13.1] Testing access without token..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/users/$USER_ID")
# Note: Spring Security may return 403 (Forbidden) instead of 401 (Unauthorized) depending on configuration
if [ "$HTTP_CODE" -eq 401 ] || [ "$HTTP_CODE" -eq 403 ]; then
    echo -e "${GREEN}✓${NC} GET /api/users/{id} - Blocked without token (Status: $HTTP_CODE)"
    PASSED_TESTS=$((PASSED_TESTS + 1))
else
    echo -e "${RED}✗${NC} GET /api/users/{id} - Blocked without token (Expected: 401 or 403, Got: $HTTP_CODE)"
    FAILED_TESTS=$((FAILED_TESTS + 1))
fi
TOTAL_TESTS=$((TOTAL_TESTS + 1))

# 13.2 Access with invalid token
echo -e "\n[13.2] Testing access with invalid token..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/users/$USER_ID" \
  -H "Authorization: Bearer invalid_token_12345")
# Note: Spring Security may return 403 (Forbidden) instead of 401 (Unauthorized) depending on configuration
if [ "$HTTP_CODE" -eq 401 ] || [ "$HTTP_CODE" -eq 403 ]; then
    echo -e "${GREEN}✓${NC} GET /api/users/{id} - Blocked with invalid token (Status: $HTTP_CODE)"
    PASSED_TESTS=$((PASSED_TESTS + 1))
else
    echo -e "${RED}✗${NC} GET /api/users/{id} - Blocked with invalid token (Expected: 401 or 403, Got: $HTTP_CODE)"
    FAILED_TESTS=$((FAILED_TESTS + 1))
fi
TOTAL_TESTS=$((TOTAL_TESTS + 1))

echo -e "\n${BLUE}═══════════════════════════════════════════════════════════${NC}"
echo -e "${BLUE}  TEST SUMMARY${NC}"
echo -e "${BLUE}═══════════════════════════════════════════════════════════${NC}\n"

echo "Total Tests: $TOTAL_TESTS"
echo -e "${GREEN}Passed: $PASSED_TESTS${NC}"
echo -e "${RED}Failed: $FAILED_TESTS${NC}"

if [ "$FAILED_TESTS" -eq 0 ]; then
    echo -e "\n${GREEN}🎉 ALL TESTS PASSED! 🎉${NC}"
    exit 0
else
    echo -e "\n${RED}❌ SOME TESTS FAILED ❌${NC}"
    exit 1
fi
