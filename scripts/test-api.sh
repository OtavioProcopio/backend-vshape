#!/bin/bash
set -e

# Configuration
BASE_URL=${BASE_URL:-"http://localhost:8080"}
EMAIL="test_$(date +%s)@vshape.com"
PASSWORD="password123"

# Colors
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

echo "🚀 Starting V-Shape API Tests..."
echo "Target: $BASE_URL"
echo "User: $EMAIL"

# Helper function to check HTTP status
check_status() {
    local expected=$1
    local actual=$2
    local message=$3
    
    if [ "$actual" -eq "$expected" ]; then
        echo -e "${GREEN}[OK]${NC} $message (Status: $actual)"
    else
        echo -e "${RED}[FAIL]${NC} $message (Expected: $expected, Got: $actual)"
        exit 1
    fi
}

# 1. Create User (FREE)
echo -e "\n1️⃣  Creating new user..."
CREATE_RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/api/users" \
  -H "Content-Type: application/json" \
  -d "{
    \"email\": \"$EMAIL\",
    \"password\": \"$PASSWORD\",
    \"nome\": \"Test User\",
    \"dataNascimento\": \"1990-01-01\",
    \"sexoBiologico\": \"MASCULINO\",
    \"alturaCm\": 180
  }")

HTTP_CODE=$(echo "$CREATE_RESPONSE" | tail -n1)
BODY=$(echo "$CREATE_RESPONSE" | head -n -1)

check_status 201 "$HTTP_CODE" "User created"

USER_ID=$(echo "$BODY" | jq -r '.id')
echo "   User ID: $USER_ID"

# 2. Login (Get Token)
echo -e "\n2️⃣  Logging in..."
LOGIN_RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/api/auth/login" \
  -H "Content-Type: application/json" \
  -d "{
    \"email\": \"$EMAIL\",
    \"password\": \"$PASSWORD\"
  }")

HTTP_CODE=$(echo "$LOGIN_RESPONSE" | tail -n1)
BODY=$(echo "$LOGIN_RESPONSE" | head -n -1)

check_status 200 "$HTTP_CODE" "Login successful"

TOKEN=$(echo "$BODY" | jq -r '.token')
echo "   Token acquired"

# 3. Protected Access WITHOUT Token
echo -e "\n3️⃣  Testing protected access (No Token)..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/users/$USER_ID")

check_status 401 "$HTTP_CODE" "Access denied without token"

# 4. Protected Access WITH Token
echo -e "\n4️⃣  Testing protected access (With Token)..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/users/$USER_ID" \
  -H "Authorization: Bearer $TOKEN")

check_status 200 "$HTTP_CODE" "Access granted with token"

# 5. Check current subscription (should be null)
echo -e "\n5️⃣  Checking current subscription (should be empty)..."
SUB_RESPONSE=$(curl -s -w "\n%{http_code}" -X GET "$BASE_URL/api/subscriptions/me" \
  -H "Authorization: Bearer $TOKEN")

HTTP_CODE=$(echo "$SUB_RESPONSE" | tail -n1)
check_status 200 "$HTTP_CODE" "Subscription endpoint accessible"

# 6. Premium Access WITHOUT subscription
echo -e "\n6️⃣  Testing PREMIUM access without subscription..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/ai/daily-tip" \
  -H "Authorization: Bearer $TOKEN")

check_status 403 "$HTTP_CODE" "Premium access blocked for free user"

# 7. Create PREMIUM subscription
echo -e "\n7️⃣  Creating PREMIUM subscription..."
SUB_CREATE_RESPONSE=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/api/subscriptions/premium" \
  -H "Authorization: Bearer $TOKEN")

HTTP_CODE=$(echo "$SUB_CREATE_RESPONSE" | tail -n1)
BODY=$(echo "$SUB_CREATE_RESPONSE" | head -n -1)

check_status 201 "$HTTP_CODE" "Premium subscription created"

SUB_TYPE=$(echo "$BODY" | jq -r '.type')
SUB_STATUS=$(echo "$BODY" | jq -r '.status')
echo "   Subscription: $SUB_TYPE ($SUB_STATUS)"

# 8. Verify subscription is active
echo -e "\n8️⃣  Verifying subscription status..."
SUB_RESPONSE=$(curl -s -w "\n%{http_code}" -X GET "$BASE_URL/api/subscriptions/me" \
  -H "Authorization: Bearer $TOKEN")

HTTP_CODE=$(echo "$SUB_RESPONSE" | tail -n1)
BODY=$(echo "$SUB_RESPONSE" | head -n -1)

check_status 200 "$HTTP_CODE" "Subscription retrieved"

IS_ACTIVE=$(echo "$BODY" | jq -r '.active')
if [ "$IS_ACTIVE" = "true" ]; then
    echo -e "${GREEN}[OK]${NC} Subscription is active"
else
    echo -e "${RED}[FAIL]${NC} Subscription should be active"
    exit 1
fi

# 9. Premium Access WITH subscription
echo -e "\n9️⃣  Testing PREMIUM access with subscription..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/ai/daily-tip" \
  -H "Authorization: Bearer $TOKEN")

check_status 200 "$HTTP_CODE" "Premium access granted with subscription"

# 10. Test AI report endpoints
echo -e "\n🔟 Testing AI report endpoints..."

HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/ai/report/daily" \
  -H "Authorization: Bearer $TOKEN")
check_status 200 "$HTTP_CODE" "Daily report endpoint works"

HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/ai/report/weekly" \
  -H "Authorization: Bearer $TOKEN")
check_status 200 "$HTTP_CODE" "Weekly report endpoint works"

# 11. Cancel subscription
echo -e "\n1️⃣1️⃣ Canceling subscription..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X DELETE "$BASE_URL/api/subscriptions/cancel" \
  -H "Authorization: Bearer $TOKEN")

check_status 204 "$HTTP_CODE" "Subscription canceled"

# 12. Premium Access after cancellation
echo -e "\n1️⃣2️⃣ Testing PREMIUM access after cancellation..."
HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/api/ai/daily-tip" \
  -H "Authorization: Bearer $TOKEN")

check_status 403 "$HTTP_CODE" "Premium access blocked after cancellation"

echo -e "\n✅ All tests passed successfully!"
echo -e "${YELLOW}📋 Summary:${NC}"
echo "   - User registration: ✓"
echo "   - Authentication (JWT): ✓"
echo "   - Protected endpoints: ✓"
echo "   - Subscription management: ✓"
echo "   - Premium access control: ✓"
echo "   - AI endpoints: ✓"
