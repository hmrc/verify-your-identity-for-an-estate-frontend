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
import views.html.components.SubHeading

class SubHeadingSpec extends ViewSpecBase {

  private val messageKey: String = "utr.caption"
  private val param: String      = "1234567890"

  "SubHeading component" must {

    "render visually hidden text by default" in {
      val view = viewFor[SubHeading](Some(emptyUserAnswers))

      val doc = asDocument(view(messageKey, param))

      assertRenderedByClass(doc, "govuk-caption-l")
      assertRenderedByClass(doc, "govuk-visually-hidden")
      assertContainsText(doc, messages(messageKey, param))
    }

    "not render visually hidden text when hiddenText is false" in {
      val view = viewFor[SubHeading](Some(emptyUserAnswers))

      val doc = asDocument(view(messageKey, param, hiddenText = false))

      assertRenderedByClass(doc, "govuk-caption-l")
      assertNotRenderedByClass(doc, "govuk-visually-hidden")
      assertContainsText(doc, messages(messageKey, param))
    }

    "render via Twirl render method" in {
      val view = viewFor[SubHeading](Some(emptyUserAnswers))

      val doc = asDocument(view.render(messageKey, param, hiddenText = true, messages))

      assertRenderedByClass(doc, "govuk-caption-l")
      assertRenderedByClass(doc, "govuk-visually-hidden")
      assertContainsText(doc, messages(messageKey, param))
    }

    "render via Twirl f method" in {
      val view = viewFor[SubHeading](Some(emptyUserAnswers))

      val doc = asDocument(view.f(messageKey, param, false)(messages))

      assertRenderedByClass(doc, "govuk-caption-l")
      assertNotRenderedByClass(doc, "govuk-visually-hidden")
      assertContainsText(doc, messages(messageKey, param))
    }
  }

}
