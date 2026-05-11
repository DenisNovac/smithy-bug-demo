$version: "2"

namespace com.github.denisnovac.smithytest

use alloy#uuidFormat
use alloy#simpleRestJson

@uuidFormat
string UserId

structure User {
    @required
    userId: UserId
}

@simpleRestJson
service UserService {
    version: "1.0.0",
    operations: [
        UserGet,
    ]
}


@readonly
@http(method: "GET", uri: "/api/user")
operation UserGet {
    output := {
        @required
        data: User
    }
    errors: []
}