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
import views.html.components.Link

class LinkSpec extends ViewSpecBase {

  private val href = "https://www.gov.uk"

  "Link component" must {

    "render a link via apply" in {
      val view = viewFor[Link](Some(emptyUserAnswers))

      val doc = asDocument(view(href, "estate-link", "site.continue"))

      assertRenderedById(doc, "estate-link")
      assert(doc.select("a#estate-link").attr("href") == href)
      assertContainsText(doc, messages("site.continue"))
    }

    "render a new-window link via Twirl render method" in {
      val view = viewFor[Link](Some(emptyUserAnswers))

      val doc = asDocument(view.render(href, "estate-link", "site.continue", true, messages))

      val link = doc.select("a#estate-link")
      link.attr("target") mustBe "_blank"
      link.attr("rel")    mustBe "noreferrer noopener"
      assertContainsText(doc, messages("site.continue"))
    }

    "render via Twirl f method" in {
      val view = viewFor[Link](Some(emptyUserAnswers))

      val doc = asDocument(view.f(href, "estate-link", "site.continue", false)(messages))

      assertRenderedById(doc, "estate-link")
      assert(doc.select("a#estate-link").attr("href") == href)
      assertContainsText(doc, messages("site.continue"))
    }
  }

}
