/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.api.models

import play.api.libs.json.{Json, OFormat}

final case class AuthStubIdentifier(key: String, value: String)

final case class AuthStubEnrolment(
  key: String,
  identifiers: Seq[AuthStubIdentifier],
  state: String = "Activated"
)

final case class AuthStubRequest(
  credId: String = "test-cred-id",
  affinityGroup: String = "Individual",
  confidenceLevel: Int = 250,
  credentialStrength: String = "strong",
  enrolments: Seq[AuthStubEnrolment] = Seq(AuthStubRequest.stcEnrolment(AuthStubRequest.DefaultStcId))
)

object AuthStubRequest {
  val DefaultStcId: String = "STC0123456789"

  def stcEnrolment(stcId: String): AuthStubEnrolment =
    AuthStubEnrolment(
      key = "HMRC-STC-ORG",
      identifiers = Seq(AuthStubIdentifier(key = "STCID", value = stcId))
    )

  def forStcId(stcId: String, affinityGroup: String = "Individual"): AuthStubRequest =
    AuthStubRequest(affinityGroup = affinityGroup, enrolments = Seq(stcEnrolment(stcId)))

  implicit val identifierFormat: OFormat[AuthStubIdentifier] = Json.format[AuthStubIdentifier]
  implicit val enrolmentFormat: OFormat[AuthStubEnrolment]   = Json.format[AuthStubEnrolment]
  implicit val format: OFormat[AuthStubRequest]              = Json.format[AuthStubRequest]
}
