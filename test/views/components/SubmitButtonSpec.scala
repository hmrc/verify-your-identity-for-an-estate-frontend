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
import views.html.components.SubmitButton

class SubmitButtonSpec extends ViewSpecBase {

  "SubmitButton component" must {

    "render the default continue button via apply" in {
      val view = viewFor[SubmitButton](Some(emptyUserAnswers))

      val doc = asDocument(view())

      assertRenderedById(doc, "submit")
      assertContainsText(doc, messages("site.continue"))
    }

    "render an override message via Twirl render method" in {
      val view = viewFor[SubmitButton](Some(emptyUserAnswers))

      val doc = asDocument(view.render(Some("notFound.button"), Some("govuk-button--secondary"), messages))

      assertRenderedById(doc, "submit")
      assertContainsText(doc, messages("notFound.button"))
    }

    "render via Twirl f method" in {
      val view = viewFor[SubmitButton](Some(emptyUserAnswers))

      val doc = asDocument(view.f(None, None)(messages))

      assertRenderedById(doc, "submit")
      assertContainsText(doc, messages("site.continue"))
    }
  }

}
