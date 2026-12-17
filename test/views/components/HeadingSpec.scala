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

package views.components

import views.ViewSpecBase
import views.html.components.Heading

class HeadingSpec extends ViewSpecBase {

  "Heading component" must {

    "render with default heading size and no optional param" in {
      val view = viewFor[Heading](Some(emptyUserAnswers))

      val doc = asDocument(view("index.heading"))

      assertRenderedByCssSelector(doc, "h1.govuk-heading-l")
      assertContainsText(doc, messages("index.heading"))
    }

    "render heading message with optional param when provided" in {
      val view = viewFor[Heading](Some(emptyUserAnswers))

      val doc = asDocument(view("utr.caption", optionalParam = Some("1234567890")))

      assertRenderedByCssSelector(doc, "h1.govuk-heading-l")
      assertContainsText(doc, messages("utr.caption", "1234567890"))
    }

    "render with custom heading size" in {
      val view = viewFor[Heading](Some(emptyUserAnswers))

      val doc = asDocument(view("index.heading", headingSize = "govuk-heading-m"))

      assertRenderedByCssSelector(doc, "h1.govuk-heading-m")
    }

    "render via Twirl render method" in {
      val view = viewFor[Heading](Some(emptyUserAnswers))

      val doc = asDocument(view.render("utr.caption", Some("1234567890"), "govuk-heading-l", messages))

      assertRenderedByCssSelector(doc, "h1.govuk-heading-l")
      assertContainsText(doc, messages("utr.caption", "1234567890"))
    }

    "render via Twirl f method" in {
      val view = viewFor[Heading](Some(emptyUserAnswers))

      val doc = asDocument(view.f("index.heading", None, "govuk-heading-m")(messages))

      assertRenderedByCssSelector(doc, "h1.govuk-heading-m")
      assertContainsText(doc, messages("index.heading"))
    }
  }

}
